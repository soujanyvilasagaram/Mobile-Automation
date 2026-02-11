package tests;

import base.BaseTest;

import java.util.List;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import Pages.CartPage;
import Pages.ProductPage;
import Pages.UserDetailsPage;

public class E2E_Testing extends BaseTest {
	

	    @Test
	    public void verifyGeneralStoreFlow() {
	    	/*UserDetailsPage user = new UserDetailsPage(driver);
			user.selectCountry("India");
		    user.enterName("Soujanya");
		    user.selectGender();
		    user.clickLetsShop();*/
		    
		    UserDetailsPage user = new UserDetailsPage(getDriver());
	        user.fillUserDetails("India", "Soujanya");
	        
	        ProductPage products = new ProductPage(getDriver());
	        List<String> selectedProducts = products.addAnyTwoProductsToCart();
	        products.clickCartIcon();

	        // Cart validation
	        CartPage cart = new CartPage(getDriver());
	        cart.verifyProductsCorrectlyAdded(selectedProducts);
			
		}



}
