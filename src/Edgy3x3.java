/**
 * Filter that applies a 3x3 Edgy transformation to sharpen edges
 * by adding Laplacian weighted average to the original pixel
 *
 * @author Uran Hayashida
 * @version 1.0
 */
public class Edgy3x3 implements Filter {

    @Override
    public void filter(PixelImage pi) {
        int[][] edgyWeight = {{-1,-1,-1},{-1,9,-1},{-1,-1,-1}};
        pi.transformNxN(pi, edgyWeight, 1);
    }
}
