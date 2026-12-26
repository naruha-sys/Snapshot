/**
 * Filter that applies an expanded 5x5 Gaussian blur transformation
 * for stronger image smoothing
 *
 * @author Uran Hayashida
 * @version 1.0
 */
public class Gaussian5x5 implements Filter {

    @Override
    public void filter(PixelImage pi) {
        int[][] gaussianWeight = {
                {1,  4,  7,  4, 1},
                {4, 16, 26, 16, 4},
                {7, 26, 41, 26, 7},
                {4, 16, 26, 16, 4},
                {1,  4,  7,  4, 1}
            };
        pi.transformNxN(pi, gaussianWeight, 256);
    }
}
