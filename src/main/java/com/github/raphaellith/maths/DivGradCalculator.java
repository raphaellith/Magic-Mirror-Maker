package com.github.raphaellith.maths;

/**
 * Utility class to calculate the gradient of a scalar field and the divergence of a vector field using finite
 * difference approximations.
 */
public class DivGradCalculator {
    // REFERENCE:
    // https://math.libretexts.org/Bookshelves/Scientific_Computing_Simulations_and_Modeling/Scientific_Computing_(Chasnov)/I%3A_Numerical_Methods/6%3A_Finite_Difference_Approximation

    /**
     * Calculate the gradient of a scalar field.
     *
     * @param field The scalar field to calculate the gradient of.
     * @return The gradient vector field.
     */
    public static VectorField getGradient(ScalarField field) {
        VectorField gradient = new VectorField(field.width, field.height);

        for (int y = 0; y < field.height; y++) {
            for (int x = 0; x < field.width; x++) {
                gradient.setElement(x, y, new Vector2D(
                        getPartialDerivativeWithRespectToX(field, x, y),
                        getPartialDerivativeWithRespectToY(field, x, y)
                ));
            }
        }

        return gradient;
    }

    /**
     * Calculate the divergence of a vector field.
     *
     * @param field The vector field to calculate the divergence of.
     * @return The divergence scalar field.
     */
    public static ScalarField getDivergence(VectorField field) {
        ScalarField xComponents = new ScalarField(field.getMapped(Vector2D::getX));
        ScalarField yComponents = new ScalarField(field.getMapped(Vector2D::getY));

        ScalarField divergence = new ScalarField(field.width, field.height);

        for (int y = 0; y < field.height; y++) {
            for (int x = 0; x < field.width; x++) {
                double divAtXY = getPartialDerivativeWithRespectToX(xComponents, x, y) +
                        getPartialDerivativeWithRespectToY(yComponents, x, y);

                divergence.setElement(x, y, divAtXY);
            }
        }

        return divergence;
    }

    /**
     * Numerically differentiate a sequence of values at index i using finite difference approximations.
     *
     * @param seq The sequence of values.
     * @param i   The index to differentiate at.
     * @return The numerical derivative at index i.
     */
    private static double numericallyDifferentiateSequence(Double[] seq, int i) {
        // On left boundary
        if (i == 0) {
            return (-3 * seq[i] + 4 * seq[i+1] - seq[i+2]) / 2.0;
        }

        // On right boundary
        if (i == seq.length - 1) {
            return (3 * seq[i] - 4 * seq[i-1] + seq[i-2]) / 2.0;
        }

        return (seq[i+1] - seq[i-1]) / 2.0;
    }

    /**
     * Get the partial derivative of a scalar field with respect to x at (x, y).
     * @param field The scalar field.
     * @param x The x coordinate.
     * @param y The y coordinate.
     * @return The partial derivative with respect to x at (x, y).
     */
    private static double getPartialDerivativeWithRespectToX(ScalarField field, int x, int y) {
        Double[] row = field.getNthRow(y);
        return numericallyDifferentiateSequence(row, x);
    }

    /**
     * Get the partial derivative of a scalar field with respect to y at (x, y).
     * @param field The scalar field.
     * @param x The x coordinate.
     * @param y The y coordinate.
     * @return The partial derivative with respect to y at (x, y).
     */
    private static double getPartialDerivativeWithRespectToY(ScalarField field, int x, int y) {
        Double[] column = field.getNthColumn(x);
        return numericallyDifferentiateSequence(column, y);
    }
}
