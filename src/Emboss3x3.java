/**
 * Filter that creates a 3D embossed effect on the image using a 3x3 directional kernel
 *
 * @author Uran Hayashida
 * @version 1.0
 */
public class Emboss3x3 implements Filter {

    @Override
    public void filter(PixelImage pi) {
        int[][] embossWeight = {{-2,-1,0},{-1,1,1},{0,1,2}};
        pi.transformNxN(pi, embossWeight, 1);
    }
}
