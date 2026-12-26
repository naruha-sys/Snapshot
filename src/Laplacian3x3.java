/**
 * Filter that applies a 3x3 Laplacian transformation
 * to detect and highlight edges in the image
 *
 * @author Uran Hayashida
 * @version 1.0
 */
public class Laplacian3x3 implements Filter {

    @Override
    public void filter(PixelImage pi) {
        int[][] laplacianWeight = {{-1,-1,-1},{-1,8,-1},{-1,-1,-1}};
        pi.transformNxN(pi, laplacianWeight, 1);
    }
}
