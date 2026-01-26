package com.github.raphaellith.filehandlers;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

/**
 * Utility class for handling image operations such as loading, cropping, saving, converting to greyscale, and resizing.
 */
public class ImageHandler {
    /**
     * Load an image from the specified file path.
     *
     * @param filePath The path to the image file.
     * @return A BufferedImage object representing the loaded image.
     * @throws IOException If an error occurs during reading the file.
     */
    public static BufferedImage loadImage(String filePath) throws IOException {
        return ImageIO.read(new File(filePath));
    }

    /**
     * Crop a section from the input image.
     *
     * @param in          The input BufferedImage to be cropped.
     * @param cropLeft    The x-coordinate of the top-left corner of the crop area.
     * @param cropTop     The y-coordinate of the top-left corner of the crop area.
     * @param cropWidth   The width of the crop area.
     * @param cropHeight  The height of the crop area.
     * @return A BufferedImage representing the cropped section.
     */
    public static BufferedImage cropImage(BufferedImage in, int cropLeft, int cropTop, int cropWidth, int cropHeight) {
        return in.getSubimage(cropLeft, cropTop, cropWidth, cropHeight);
    }

    /**
     * Save a BufferedImage to the specified file path.
     *
     * @param image    The BufferedImage to be saved.
     * @param filePath The path where the image will be saved.
     * @throws IOException If an error occurs during writing the file.
     */
    public static void saveImage(BufferedImage image, String filePath) throws IOException {
        String[] substrings = filePath.split("\\.");
        String format = substrings[substrings.length - 1];
        ImageIO.write(image, format, new File(filePath));
    }

    /**
     * Convert a BufferedImage to greyscale.
     *
     * @param image The input BufferedImage to be converted.
     * @return A BufferedImage representing the greyscale version of the input image.
     */
    public static BufferedImage toGreyscale(BufferedImage image) {
        for (int x = 0; x < image.getWidth(); x++) {
            for (int y = 0; y < image.getHeight(); y++) {
                int rgb = image.getRGB(x, y);

                int greyscaleValue = toGreyscaleValue(rgb);
                Color greyscaleColor = new Color(greyscaleValue, greyscaleValue, greyscaleValue);

                image.setRGB(x, y, greyscaleColor.getRGB());
            }
        }
        return image;
    }

    /**
     * Convert an RGB integer value to a greyscale value.
     *
     * @param rgb The RGB integer value.
     * @return The greyscale value.
     */
    public static int toGreyscaleValue(int rgb) {
        int r = (rgb >> 16) & 0xff;
        int g = (rgb >> 8) & 0xff;
        int b = rgb & 0xff;

        return (r + g + b) / 3;
    }

    /**
     * Scale a BufferedImage by a given factor.
     *
     * @param image The input BufferedImage to be scaled.
     * @param scale The scaling factor.
     * @return A BufferedImage representing the scaled image.
     */
    public static BufferedImage scaleBy(BufferedImage image, double scale) {
        return resize(image, (int) Math.round(image.getWidth() * scale), (int) Math.round(image.getHeight() * scale));
    }

    /**
     * Resize a BufferedImage to the specified width and height.
     *
     * @param image        The input BufferedImage to be resized.
     * @param targetWidth  The target width.
     * @param targetHeight The target height.
     * @return A BufferedImage representing the resized image.
     */
    public static BufferedImage resize(BufferedImage image, int targetWidth, int targetHeight) {
        BufferedImage resizedImage = new BufferedImage(targetWidth, targetHeight, BufferedImage.TYPE_INT_RGB);
        Graphics2D graphics2D = resizedImage.createGraphics();
        graphics2D.drawImage(image, 0, 0, targetWidth, targetHeight, null);
        graphics2D.dispose();
        return resizedImage;
    }
}
