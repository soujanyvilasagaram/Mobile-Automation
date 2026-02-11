package Pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;


public class CartPage {
	

	    AndroidDriver driver;

	    public CartPage(AndroidDriver driver) {
	        this.driver = driver;
	    }

	    // Locator
	    By cartProductNames = By.id("com.androidsample.generalstore:id/productName");

	    // Validation
	    public void verifyProductsCorrectlyAdded(List<String> expectedProducts) {

	        List<WebElement> cartItems = driver.findElements(cartProductNames);
	        List<String> actualProducts = new ArrayList<>();

	        for (WebElement item : cartItems) {
	            actualProducts.add(item.getText());
	        }

	        Assert.assertEquals(
	                actualProducts.size(),
	                expectedProducts.size(),
	                "Number of products in cart is incorrect"
	        );

	        Assert.assertTrue(
	                actualProducts.containsAll(expectedProducts),
	                "Cart does not contain the selected products"
	        );
	    }
   

}
