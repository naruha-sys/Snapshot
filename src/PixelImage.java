import java.awt.image.BufferedImage;
import java.awt.image.Raster;
import java.awt.image.WritableRaster;

/**
 * Provides an interface to a picture as an array of Pixels
 *
 * @author Uran Hayashida
 * @version 1.0
 */
public class PixelImage {
    private BufferedImage myImage;
    private int width;
    private int height;

    /**
     * Maps this PixelImage to a real image
     * @param bi The image
     */
    public PixelImage(BufferedImage bi) {
        // initializes instance variables
        this.myImage = bi;
        this.width = bi.getWidth();
        this.height = bi.getHeight();
    }

    /**
     * Returns the width of the image
     */
    public int getWidth() {
        return this.width;
    }

    /**
     * Returns the height of the image
     */
    public int getHeight() {
        return this.height;
    }

    /**
     * Returns the BufferedImage of this PixelImage
     */
    public BufferedImage getImage() {
        return this.myImage;
    }

    /**
     * Returns the image's pixel data as an array of Pixels.
     * Pixel[x][y]: first dimension is width, second is height.
     *
     * @return The array of pixels
     */
    public Pixel[][] getData() {
        Raster r = this.myImage.getRaster();
        Pixel[][] data = new Pixel[r.getHeight()][r.getWidth()];
        int[] samples = new int[3];

        for (int row = 0; row < r.getHeight(); row++) {
            for (int col = 0; col < r.getWidth(); col++) {
                samples = r.getPixel(col, row, samples);
                Pixel newPixel = new Pixel(samples[0], samples[1], samples[2]);
                data[row][col] = newPixel;
            }
        }
        return data;
      }

    /**
     * Sets the image's pixel data from an array.
     * This array matches that returned by getData().
     * Throws an error if an array does not match the image's dimensions or
     * has pixels with invalid values (not 0-255)
     *
     * @param data The array to pull from
     */
    public void setData(Pixel[][] data) {
        int[] pixelValues = new int[3]; // a temporary array to hold r,g,b values
        WritableRaster wr = this.myImage.getRaster();

      if (data.length != wr.getHeight()) {
        throw new IllegalArgumentException("Array size does not match");
      } else if (data[0].length != wr.getWidth()) {
        throw new IllegalArgumentException("Array size does not match");
      }

      for (int row = 0; row < wr.getHeight(); row++) {
        for (int col = 0; col < wr.getWidth(); col++) {
          pixelValues[0] = data[row][col].red;
          pixelValues[1] = data[row][col].green;
          pixelValues[2] = data[row][col].blue;
          wr.setPixel(col, row, pixelValues);
        }
      }
    }

    public void transformNxN(PixelImage pi, int[][] weight, int scale) {

        int height = pi.getHeight();
        int width = pi.getWidth();
        Pixel[][] newData = new Pixel[height][width];
        Pixel[][] data = pi.getData();

        for (int r = 0; r < height; r++) {
            for (int c = 0; c < width; c++) {
                newData[r][c] = new Pixel(data[r][c].red, data[r][c].green, data[r][c].blue);
            }
        }

        int radius = weight.length / 2;
        for (int row = radius; row < pi.getHeight() - radius; row++) {
            for (int col = radius; col < pi.getWidth() - radius; col++) {
                int redSum = 0;
                int greenSum = 0;
                int blueSum = 0;

                // calculates each pixel
                for (int i = -radius; i <= radius; i++) {
                    for (int j = -radius; j <= radius; j++) {
                        Pixel temp = data[row + i][col + j];
                        int w = weight[radius + i][radius + j];
                        redSum += temp.red * w;
                        greenSum += temp.green * w;
                        blueSum += temp.blue * w;
                    }
                }

                newData[row][col].red = clampToPxRange(redSum /scale);
                newData[row][col].green = clampToPxRange(greenSum /scale);
                newData[row][col].blue = clampToPxRange(blueSum /scale);
            }
        }
        pi.setData(newData);
    }

    public int clampToPxRange(int pixel) {

        if (pixel < 0) {
            return 0;
        }
        if (pixel > 255) {
            return 255;
        }
        return pixel;
    }
}
