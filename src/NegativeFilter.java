/**
 * Filter that makes the all pixels negative
 * by subtracting each RGB value from 255
 *
 * @author Uran Hayashida
 * @version 1.0
 */
public class NegativeFilter implements Filter {
    @Override
    public void filter(PixelImage pi) {
        Pixel[][] data = pi.getData();

        for (int row = 0; row < pi.getHeight(); row++) {
            for (int col = 0; col < pi.getWidth(); col++) {
                data[row][col].red = 255 - data[row][col].red;
                data[row][col].green = 255 - data[row][col].green;
                data[row][col].blue = 255 - data[row][col].blue;
            }
        }
        pi.setData(data);
    }
}
