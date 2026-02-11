package base;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class BaseTest {
	
	//protected AndroidDriver driver;
	
	private static ThreadLocal<AndroidDriver> driver = new ThreadLocal<>();

    public AndroidDriver getDriver() {
        return driver.get();
    }
	
	@Parameters({"deviceName", "platformVersion", "systemPort"})
	
	@BeforeMethod
	public void setup(String deviceName, String platformVersion, String systemPort) throws MalformedURLException {
		
		UiAutomator2Options op= new UiAutomator2Options();
		
		
		op.setDeviceName(deviceName);
		op.setPlatformName("Android");
		op.setAutomationName("UIAutomator2");
		op.setUdid("ZD222L2F4N");
		//op.setUdid("192.168.1.4:5555");
		op.setPlatformVersion(platformVersion);
		op.setAppPackage("com.androidsample.generalstore"); 
		op.setAppActivity("com.androidsample.generalstore.MainActivity"); 
		
		op.setSystemPort(Integer.parseInt(systemPort));
		
		URL url = new URL(" http://127.0.0.1:4723/");
		
		AndroidDriver adriver = new AndroidDriver(url,op);
		
		
		 adriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	     driver.set(adriver);
		
	}
	
	
	public static String captureScreen(String testName, AndroidDriver driver)
	        throws IOException {

	    String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss")
	            .format(new Date());

	    String path = System.getProperty("user.dir") +
	            "/screenshots/" + testName + "_" + timeStamp + ".png";

	    File source = ((TakesScreenshot) driver)
	            .getScreenshotAs(OutputType.FILE);

	    File destination = new File(path);
	    source.renameTo(destination);

	    return path;
	}
	
	
	@AfterMethod
	public void teardown() {
		/*if (driver != null) {
        driver.quit();
    }*/
	if (getDriver() != null) {
        getDriver().quit();
        driver.remove();
    }
	}

}
