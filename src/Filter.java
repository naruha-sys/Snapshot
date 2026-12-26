/**
 * Filter interface for methods that modify images
 *
 * @author Uran Hayashida
 * @version 1.0
 */
public interface Filter {

    /**
     * @param  theImage The image to modify
     * @throws Exception
     */
    void filter(PixelImage theImage);
}
