package Pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class ProductPage {
	

	    AndroidDriver driver;
	    
	    List<String> selectedProducts = new ArrayList<>();

	    public ProductPage(AndroidDriver driver) {
	        this.driver = driver;
	    }

	    By productNames = By.id("com.androidsample.generalstore:id/productName");
	    By addToCartBtns = By.id("com.androidsample.generalstore:id/productAddCart");
	    By cartIcon = By.id("com.androidsample.generalstore:id/appbar_btn_cart");

	  /*  public void addTwoProducts() {

	        List products = driver.findElements(addToCartBtns);
	        ((WebElement) products.get(0)).click();
	        ((WebElement) products.get(1)).click();
	    }
*/
	    public void goToCart() {
	        driver.findElement(cartIcon).click();
	    }
	    
	        // Scroll (generic scroll down)
	        public void scrollDown() {
	            driver.findElement(AppiumBy.androidUIAutomator(
	                    "new UiScrollable(new UiSelector().scrollable(true))"
	                            + ".scrollForward()"));
	        }

	        // Add any two products & store their names
	        public List<String> addAnyTwoProductsToCart() {

	            List<WebElement> products = driver.findElements(productNames);
	            List<WebElement> addButtons = driver.findElements(addToCartBtns);

	            for (int i = 0; i < products.size(); i++) {
	                selectedProducts.add(products.get(i).getText());
	                addButtons.get(i).click();

	                if (selectedProducts.size() == 2) {
	                    break;
	                }
	            }
				return selectedProducts; 
	        }

	        public List<String> getSelectedProducts() {
	            return selectedProducts;
	        }

	        public void clickCartIcon() {
	            driver.findElement(cartIcon).click();
	        }
	    
	        
	        
	        //validation
	        public void verifyProductsInCart(List<String> expectedProducts) {

	            List<WebElement> cartItems = driver.findElements(productNames);
	            List<String> actualProducts = new ArrayList<>();

	            for (WebElement item : cartItems) {
	                actualProducts.add(item.getText());
	            }

	            Assert.assertTrue(
	                    actualProducts.containsAll(expectedProducts),
	                    "Selected products are not correctly added to cart"
	            );
	        }



}
