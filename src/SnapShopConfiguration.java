/**
 * A class to configure the SnapShop application
 *
 * @author Uran Hayashida
 * @version 1.0
 */
public class SnapShopConfiguration {

    /**
     * Method to configure the SnapShop
     *
     * @param theShop A pointer to the application
     */
    public static void configure(SnapShop theShop) {
        theShop.setDefaultFilename("JapaneseGarden.jpg");
        theShop.addFilter(new FlipHorizontalFilter(), "Flip Horizontal");
        theShop.addFilter(new FlipVerticalFilter(), "Flip Vertical");
        theShop.addFilter(new NegativeFilter(), "Negative");
        theShop.addFilter(new Gaussian3x3(), "Gaussian 3x3");
        theShop.addFilter(new Laplacian3x3(), "Laplacian 3x3");
        theShop.addFilter(new UnsharpMasking3x3(), "Unsharp Masking 3x3");
        theShop.addFilter(new Edgy3x3(), "Edgy 3x3");
        theShop.addFilter(new Emboss3x3(), "Emboss 3x3");
        theShop.addFilter(new Median3x3(), "Median 3x3");
        theShop.addFilter(new Gaussian5x5(), "Gaussian 5x5");
    }
}
