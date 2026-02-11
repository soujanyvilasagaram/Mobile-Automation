package tests;

import java.util.List;

import org.testng.annotations.Test;

import Pages.CartPage;
import Pages.ProductPage;
import Pages.UserDetailsPage;
import base.BaseTest;

public class TC03_CartScreen extends BaseTest {
	
	 @Test
	    public void verifyProductsAreCorrectlyAddedInCart() {

	        // Navigate to Products screen
	    	        
	        UserDetailsPage user = new UserDetailsPage(getDriver());
	        user.fillUserDetails("India", "Soujanya");
	        
	        
	     // Add products
	        ProductPage products = new ProductPage(getDriver());
	        List<String> selectedProducts = products.addAnyTwoProductsToCart();
	        products.clickCartIcon();

	        // Cart validation
	        CartPage cart = new CartPage(getDriver());
	        cart.verifyProductsCorrectlyAdded(selectedProducts);

	
	 }
}
