package tests;




import base.BaseTest;
import org.testng.annotations.Test;
import Pages.CartPage;
import Pages.ProductPage;
import Pages.UserDetailsPage;

import java.util.List;

public class TC02_ProductsToCart extends BaseTest {
	
	

	    @Test
	    public void validateProductsAddedToCart() {

	        // Navigate to Products screen first
	        
	        UserDetailsPage user = new UserDetailsPage(getDriver());
	        user.fillUserDetails("India", "Soujanya");

	        // Products screen actions
	        ProductPage productsPage = new ProductPage(getDriver());
	        productsPage.scrollDown();
	        productsPage.addAnyTwoProductsToCart();

	        List<String> selectedProducts = productsPage.getSelectedProducts();
	        productsPage.clickCartIcon();

	        // Cart validation
	        productsPage.verifyProductsInCart(selectedProducts);
	    }
	

	
	

}
