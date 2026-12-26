/**
 * Filter that applies a 3x3 median transformation to remove noise
 * while preserving sharp edges
 *
 * @author Uran Hayashida
 * @version 1.0
 */
public class Median3x3 implements Filter {

    @Override
    public void filter(PixelImage pi) {
        Pixel[][] data = pi.getData();
        int height = pi.getHeight();
        int width = pi.getWidth();
        Pixel[][] newData = new Pixel[height][width];

        for (int r = 0; r < height; r++) {
            for (int c = 0; c < width; c++) {
                newData[r][c] = new Pixel(data[r][c].red, data[r][c].green, data[r][c].blue);
            }
        }

        int[] rNeighbors = new int[9];
        int[] gNeighbors = new int[9];
        int[] bNeighbors = new int[9];

        for (int row = 1; row < height - 1; row++) {
            for (int col = 1; col < width - 1; col++) {

                int count = 0;
                for (int i = -1; i <= 1; i++) {
                    for (int j = -1; j <= 1; j++) {
                        Pixel p = data[row + i][col + j];
                        rNeighbors[count] = p.red;
                        gNeighbors[count] = p.green;
                        bNeighbors[count] = p.blue;
                        count++;
                    }
                }

                java.util.Arrays.sort(rNeighbors);
                java.util.Arrays.sort(gNeighbors);
                java.util.Arrays.sort(bNeighbors);

                newData[row][col] = new Pixel(rNeighbors[4], gNeighbors[4], bNeighbors[4]);
            }
        }
        pi.setData(newData);
    }
}
