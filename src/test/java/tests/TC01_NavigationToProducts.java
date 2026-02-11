package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.ProductPage;
import Pages.UserDetailsPage;
import base.BaseTest;

public class TC01_NavigationToProducts extends BaseTest {
	
	@Test
	public void verifyNavigation() {
		
		/*
		
		UserDetailsPage user = new UserDetailsPage(driver);
		user.selectCountry("India");
	    user.enterName("Soujanya");
	    user.selectGender();
	    user.clickLetsShop();*/
		
		UserDetailsPage user = new UserDetailsPage(getDriver());
        user.fillUserDetails("India", "Soujanya");

        Assert.assertTrue(
                user.isProductsPageDisplayed(),
                "User is not navigated to Products screen"
        );
	}
	
}
