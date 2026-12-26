/**
 * Filter that applies a 3x3 Unsharp Masking transformation to sharpen image details
 * by subtracting the Gaussian weighted average.
 *
 * @author Uran Hayashida
 * @version 1.0
 */
public class UnsharpMasking3x3 implements Filter {

    @Override
    public void filter(PixelImage pi) {
        int[][] unsharpMaskingWeight = {{-1,-2,-1},{-2,28,-2},{-1,-2,-1}};
        pi.transformNxN(pi, unsharpMaskingWeight, 16);
    }
}
