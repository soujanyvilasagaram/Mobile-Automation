package Pages;

import org.openqa.selenium.By;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class UserDetailsPage {
	
	AndroidDriver driver;
	
	public UserDetailsPage(AndroidDriver driver){
		this.driver=driver;
	}
	//elements
	By dropdown = By.id("android:id/text1");
	
	By textbox=By.id("com.androidsample.generalstore:id/nameField");
	
	By femaleradiobtn=By.id("com.androidsample.generalstore:id/radioFemale");
	
	By letshopbtn = By.id("com.androidsample.generalstore:id/btnLetsShop");
	
	
	//functions
	
	/*
	public void selectCountry(String country) {
		driver.findElement(dropdown).click();
		//driver.findElement(By.xpath("//android.widget.TextView[@text='"+country+"']")).click();
		 driver.findElement(AppiumBy.androidUIAutomator(
			        "new UiScrollable(new UiSelector().scrollable(true))" +
			        ".scrollIntoView(new UiSelector().text(\"" + country + "\"))"
			    )).click();
	}
	public void enterName(String name) {
        driver.findElement(textbox).sendKeys(name);
        driver.hideKeyboard();
    }

    public void selectGender() {
        driver.findElement(femaleradiobtn).click();
    }

    public void clickLetsShop() {
        driver.findElement(letshopbtn).click();
    }
    */
    
    
    public void fillUserDetails(String country, String name) {
        
        driver.findElement(dropdown).click();
		//driver.findElement(By.xpath("//android.widget.TextView[@text='"+country+"']")).click();
		 driver.findElement(AppiumBy.androidUIAutomator(
			        "new UiScrollable(new UiSelector().scrollable(true))" +
			        ".scrollIntoView(new UiSelector().text(\"" + country + "\"))"
			    )).click();
      
        driver.findElement(textbox).sendKeys(name);
        driver.hideKeyboard();
        driver.findElement(femaleradiobtn).click();
        driver.findElement(letshopbtn).click();
    }
    
    
    By productList = By.id("com.androidsample.generalstore:id/productName");

    public boolean isProductsPageDisplayed() {
        return driver.findElements(productList).size() > 0;
    }
	
	

}
