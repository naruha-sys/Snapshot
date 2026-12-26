/**
 * Filter that applies a 3x3 Gaussian blur transformation using weighted averages
 *
 * @author Uran Hayashida
 * @version 1.0
 */
public class Gaussian3x3 implements Filter {

    @Override
    public void filter(PixelImage pi) {
        int[][] gaussianWeight = {{1,2,1},{2,4,2},{1,2,1}};
        pi.transformNxN(pi, gaussianWeight, 16);
    }
}
