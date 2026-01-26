package com.github.raphaellith;

import com.github.raphaellith.filehandlers.ImageHandler;
import com.github.raphaellith.maths.*;

import java.awt.image.BufferedImage;

/**
 * Main class for generating a magic mirror lens based on a target image.
 */
public class MagicMirrorMaker {
    private static final double refractiveIndexOfAir = 1;
    private static final double refractiveIndexOfLens = 1.2;
    private static final double imageDistanceToLensWidthRatio = 4;

    /*
    TESTS FOR DIFFERENT OVERCORRECTION VALUES

    Value       Max diff after 10000 updates
    1.0         4.00 E-7
    1.0625      3.27 E-7
    1.125       2.98 E-7
    1.1875      3.20 E-7
    1.25        3.36 E-7
    1.5         3.54 E-7
    1.75        5.5 E-7
    1.9         1.48 E-6
    1.94        2.52 E-6
     */

    private static final double poissonOvercorrectionFactor = 1.125;
    private static final double poissonStabilisationThreshold = 1e-10;
    private static final int poissonMaxUpdates = 150000;

    public static void main(String[] args) {
        long startTime = System.nanoTime();

        try {
            run();
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            long endTime = System.nanoTime();
            long runtime = (endTime - startTime) / 1000000000;  // in seconds
            System.out.println("FINAL RUNTIME: " + runtime + " secs");
        }
    }

    public static void run() throws Exception {
        BufferedImage image = ImageHandler.loadImage("Files/UncroppedImage.jpg");

        image = ImageHandler.cropImage(image, 648, 60, 1024, 1024);
        ImageHandler.saveImage(image, "Files/cropped.png");

        ScalarField targetBrightnesses = new ScalarField(image);

        Lens lens = getMorphedLens(targetBrightnesses, 5);

        ScalarField heightmap = computeHeightMapOfLens(lens, 3);

        lens.exportToOBJ("Files/lens.obj", heightmap);
        System.out.println(lens);
    }

    public static String createCSVFileName(String identifier, int iterations) {
        return "Files/" + identifier + iterations + ".csv";
    }

    public static Lens getMorphedLens(ScalarField targetBrightnesses, int numOfIterations) throws Exception {
        Lens lens = new Lens(targetBrightnesses.getWidth(), targetBrightnesses.getHeight());

        for (int i = 0; i < numOfIterations; i++) {
            ScalarField loss = lens.getLoss(targetBrightnesses);
            loss.exportToCSV(createCSVFileName("loss", i));

            ScalarField phi = PoissonSolver.solvePoisson(
                    loss,
                    poissonOvercorrectionFactor,
                    PoissonBoundaryConditions.NEUMANN,
                    PoissonMethod.GAUSS_SEIDEL,
                    poissonStabilisationThreshold,
                    poissonMaxUpdates
            );
            phi.exportToCSV(createCSVFileName("poissonSolution", i));

            VectorField velField = DivGradCalculator.getGradient(phi);  // = gradient(phi)

            velField.exportToCSV(createCSVFileName("velField", i));

            lens.marchPointsBasedOnVelocityField(velField);
            lens.exportToCSV(createCSVFileName("postMarchingLens", i));
        }

        return lens;
    }

    public static ScalarField computeHeightMapOfLens(Lens lens, int numOfIterations) throws Exception {
        double imageDistance = lens.getWidth() * imageDistanceToLensWidthRatio;

        ScalarField matrixFilledWithImageDistance = ScalarField.filledWith(lens.getWidth(), lens.getHeight(), imageDistance);

        ScalarField screenDistance;

        ScalarField heightmap = ScalarField.filledWith(lens.getWidth(), lens.getHeight(), 0d);

        for (int i = 0; i < numOfIterations; i++) {
            screenDistance = matrixFilledWithImageDistance.minus(heightmap);

            VectorField surfaceNormals = lens.getSurfaceNormals(refractiveIndexOfAir, refractiveIndexOfLens, screenDistance);

            ScalarField divOfSurfaceNormals = DivGradCalculator.getDivergence(surfaceNormals);

            heightmap = PoissonSolver.solvePoisson(
                divOfSurfaceNormals,
                poissonOvercorrectionFactor,
                PoissonBoundaryConditions.NEUMANN,
                PoissonMethod.GAUSS_SEIDEL,
                poissonStabilisationThreshold,
                poissonMaxUpdates
            );

            heightmap.exportToCSV(createCSVFileName("heightmap", i));
        }

        return heightmap;
    }
}
