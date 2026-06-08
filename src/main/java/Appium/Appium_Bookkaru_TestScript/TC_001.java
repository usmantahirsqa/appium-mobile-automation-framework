package Appium.Appium_Bookkaru_TestScript;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;
//import io.appium.java_client.MobileBy;
import io.appium.java_client.android.AndroidDriver;


public class TC_001 {

   // @SuppressWarnings("deprecation")
	public static void main(String[] args) throws MalformedURLException, InterruptedException, Exception {
		  DesiredCapabilities caps = new DesiredCapabilities();
	        
	        // Correct W3C compliant caps
	        caps.setCapability("platformName", "Android");
	        caps.setCapability("appium:platformVersion", "14");
	        caps.setCapability("appium:deviceName", "Android Emulator");
	        caps.setCapability("appium:app", "D:\\Bookkaru.apk"); // APK or .app path

	        // Start driver session
	        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), caps);
		
			// Wait for app to fully initialize
			
			Thread.sleep(5000);
        System.out.println("✅ App launched successfully!");
		

//
////        
       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
       WebElement allowBtn = wait.until(ExpectedConditions.elementToBeClickable(
               AppiumBy.id("com.android.permissioncontroller:id/permission_allow_button")
        ));
        allowBtn.click();
		
		
		
		
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(20));

     // Wait until element is visible
     wait1.until(ExpectedConditions.visibilityOfElementLocated(
         AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"\"]/android.view.ViewGroup")
     )).click();

     
     WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(20));

   // Wait until element is visible
   wait2.until(ExpectedConditions.visibilityOfElementLocated(
       AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"\"]/android.view.ViewGroup")
   )).click();

   
   WebDriverWait wait3 = new WebDriverWait(driver, Duration.ofSeconds(20));

  // Wait until element is visible
  wait3.until(ExpectedConditions.visibilityOfElementLocated(
      AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"\"]/android.view.ViewGroup")
  )).click();
  
  
  WebDriverWait wait4 = new WebDriverWait(driver, Duration.ofSeconds(10));
  WebElement element = wait4.until(ExpectedConditions.elementToBeClickable(
          AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"\"]/android.view.ViewGroup")
  ));
  element.click();
     
  WebDriverWait wait5 = new WebDriverWait(driver, Duration.ofSeconds(10));
  WebElement el = wait5.until(ExpectedConditions.elementToBeClickable(
          AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\", Bus\"]/android.view.ViewGroup")
  ));
  el.click();
  
  
  WebDriverWait wait12 = new WebDriverWait(driver, Duration.ofSeconds(10));
  WebElement element11 = wait12.until(ExpectedConditions.elementToBeClickable(
          AppiumBy.xpath("//android.widget.TextView[@text=\"City\"]")
  ));
  element11.click();

  
  WebDriverWait wait6 = new WebDriverWait(driver, Duration.ofSeconds(10));
  WebElement searchBox = wait6.until(
          ExpectedConditions.elementToBeClickable(
                  AppiumBy.xpath("//android.widget.EditText[@text='Search Destination']")
          )
  );

  // Clear (optional, in case something is pre-filled)
  searchBox.clear();

  // Type "Lahore"
  searchBox.sendKeys("Lahore");

  // Optionally hide the keyboard
  driver.hideKeyboard();

  WebDriverWait wait7 = new WebDriverWait(driver, Duration.ofSeconds(20));

  // Wait until element is visible
  wait7.until(ExpectedConditions.visibilityOfElementLocated(
      AppiumBy.xpath("//android.widget.TextView[@text=\"LAHORE\"]")
  )).click();
  
  
  WebDriverWait wait13 = new WebDriverWait(driver, Duration.ofSeconds(10));
  WebElement element12 = wait13.until(ExpectedConditions.elementToBeClickable(
          AppiumBy.xpath("(//android.widget.TextView[@text=\"City\"])[1]")
  ));
  element12.click();
  
  WebDriverWait wait9 = new WebDriverWait(driver, Duration.ofSeconds(10));
  WebElement searchBox1 = wait9.until(
          ExpectedConditions.elementToBeClickable(
                  AppiumBy.xpath("//android.widget.EditText[@text=\"Search Destination\"]")
          )
  );

  // Clear (optional, in case something is pre-filled)
  searchBox1.clear();

  // Type "Hall Road"
  searchBox1.sendKeys("Hall");

  // Optionally hide the keyboard
  driver.hideKeyboard();

  
  WebDriverWait wait10 = new WebDriverWait(driver, Duration.ofSeconds(20));

  // Wait until element is visible
  wait10.until(ExpectedConditions.visibilityOfElementLocated(
      AppiumBy.xpath("//android.widget.TextView[@text=\"Hall Road\"]")
  )).click();
  

  // Wait until element is visible
  wait10.until(ExpectedConditions.visibilityOfElementLocated(
      AppiumBy.xpath("//android.widget.TextView[@text=\"Search Buses\"]")
  )).click();

  
 
  
  WebDriverWait wait15 = new WebDriverWait(driver, Duration.ofSeconds(20));

  WebElement element2 = wait15.until(
		    ExpectedConditions.elementToBeClickable(
		        AppiumBy.xpath("//android.widget.TextView[@text=\"07\"]")
		    )
		);
element2.click();
WebDriverWait wait16 = new WebDriverWait(driver, Duration.ofSeconds(20));

WebElement element3 = wait16.until(
	    ExpectedConditions.elementToBeClickable(
	        AppiumBy.xpath("(//android.widget.TextView[@text=\"View Timings\"])[3]")
	    )
	    );
element3.click();
  

driver.findElement(AppiumBy.androidUIAutomator(
	    "new UiScrollable(new UiSelector().scrollable(true))" +
	    ".scrollIntoView(new UiSelector().text(\"Rs.1/-\"));"
	));

  wait10.until(ExpectedConditions.visibilityOfElementLocated(
	      AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"LAHORE, 12:00, Hall Road , 18:30\"]")
	  )).click();
  
  
  
  
  WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(20));
  WebElement element5 = wait17.until(ExpectedConditions.elementToBeClickable(
          AppiumBy.xpath("//android.widget.EditText[@resource-id=\"text-input-outlined\" and @text=\"Email\"]")
  ));
  element5.click();

  
  WebDriverWait wait18 = new WebDriverWait(driver, Duration.ofSeconds(20));
 
  // Optionally hide the keyboard
  

  WebElement EmailField = wait18.until(
		    ExpectedConditions.elementToBeClickable(
		        AppiumBy.xpath("//android.widget.EditText[@resource-id=\"text-input-outlined\" and @text=\"Email\"]")
		    )
		);
		EmailField.sendKeys("usmantahirsqa@yopmail.com");

		

		  WebDriverWait wait20 = new WebDriverWait(driver, Duration.ofSeconds(20));
		  WebElement element10 = wait17.until(ExpectedConditions.elementToBeClickable(
		          AppiumBy.xpath("//android.widget.EditText[@resource-id=\"text-input-outlined\" and @text=\"Password\"]")
		  ));
		  element10.click();

		  WebDriverWait wait19 = new WebDriverWait(driver, Duration.ofSeconds(20));

  WebElement passwordField = wait19.until(
		    ExpectedConditions.elementToBeClickable(
		        AppiumBy.xpath("//android.widget.EditText[@resource-id=\"text-input-outlined\" and @text=\"Password\"]")
		    )
		);
		passwordField.sendKeys("Password@123");

  // Optionally hide the keyboard
		  WebDriverWait wait40 = new WebDriverWait(driver, Duration.ofSeconds(20));

		  WebElement signInButton = wait40.until(
				    ExpectedConditions.elementToBeClickable(
				        AppiumBy.xpath("//android.widget.TextView[@text=\"Sign In\"]")
				    )
				);
				
		  signInButton.click();
		  
  wait10.until(ExpectedConditions.visibilityOfElementLocated(
	      AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"LAHORE, 12:00, Hall Road , 18:30\"]")
	  )).click();
  
  
  
  
  WebDriverWait wait21 = new WebDriverWait(driver, Duration.ofSeconds(20));
  WebElement element9 = wait21.until(ExpectedConditions.elementToBeClickable(
          AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"7\"]/android.view.ViewGroup")
  ));
  element9.click();
  
  WebDriverWait wait22 = new WebDriverWait(driver, Duration.ofSeconds(20));
  WebElement ele11 = wait22.until(ExpectedConditions.elementToBeClickable(
          AppiumBy.xpath("(//android.widget.TextView[@text=\"\"])[2]")
  )
		  );
  ele11.click();
  
  
  
  WebDriverWait wait23 = new WebDriverWait(driver, Duration.ofSeconds(20));
  WebElement ele12 = wait23.until(ExpectedConditions.elementToBeClickable(
          AppiumBy.xpath("//android.widget.TextView[@text=\"Next\"]")
  )
		  );
  ele12.click();
  
  WebDriverWait wait24 = new WebDriverWait(driver, Duration.ofSeconds(20));
  WebElement ele13 = wait24.until(ExpectedConditions.elementToBeClickable(
          AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"Select Terminal\"]")
  )
		  );
  ele13.click();

  
  
  WebDriverWait wait25 = new WebDriverWait(driver, Duration.ofSeconds(20));
  WebElement ele14 = wait25.until(ExpectedConditions.elementToBeClickable(
          AppiumBy.xpath("//android.widget.TextView[@text=\"Faisal Movers-Abdullah Terminal Lhr\"]")
  )
		  );
  ele14.click();
  
  
  
  WebDriverWait wait26 = new WebDriverWait(driver, Duration.ofSeconds(20));
  WebElement ele15 = wait26.until(ExpectedConditions.elementToBeClickable(
          AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"Proceed!\"]")
  )
		  );
  ele15.click();
  
  

  WebDriverWait wait27 = new WebDriverWait(driver, Duration.ofSeconds(20));
  WebElement element17 = wait27.until(ExpectedConditions.elementToBeClickable(
          AppiumBy.xpath("//android.widget.EditText[@text=\"Full Name\"]")
  ));
  element17.click();

  WebDriverWait wait28 = new WebDriverWait(driver, Duration.ofSeconds(20));

WebElement fullNameField = wait28.until(
    ExpectedConditions.elementToBeClickable(
        AppiumBy.xpath("//android.widget.EditText[@text=\"Full Name\"]")
    )
);
fullNameField.sendKeys("Muhammad Usman Tahir");
  

WebDriverWait wait281 = new WebDriverWait(driver, Duration.ofSeconds(20));
WebElement element18 = wait281.until(ExpectedConditions.elementToBeClickable(
        AppiumBy.xpath("//android.widget.EditText[@text=\"CNIC\"]")
));
element18.click();

WebDriverWait wait29 = new WebDriverWait(driver, Duration.ofSeconds(20));

WebElement cnicField = wait29.until(
  ExpectedConditions.elementToBeClickable(
      AppiumBy.xpath("//android.widget.EditText[@text=\"CNIC\"]")
  )
);
cnicField.sendKeys("3520266422421");

driver.hideKeyboard();
  


driver.findElement(
	    AppiumBy.androidUIAutomator(
	        "new UiScrollable(new UiSelector().scrollable(true))" +
	        ".scrollIntoView(new UiSelector().text(\"I agree to Bookkaru Terms and Conditions\"))"
	    )
	).click();

WebDriverWait wait31 = new WebDriverWait(driver, Duration.ofSeconds(20));
WebElement ele22 = wait31.until(ExpectedConditions.elementToBeClickable(
        AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"Check Out\"]")
)
		  );
ele22.click();


//driver.findElement(
//	    AppiumBy.androidUIAutomator(
//	        "new UiScrollable(new UiSelector().scrollable(true))" +
//	        ".scrollIntoView(new UiSelector().text(\"I agree to Bookkaru Terms and Conditions\"))"
//	    )
//	).click();

//WebDriverWait wait30 = new WebDriverWait(driver, Duration.ofSeconds(20));
//WebElement ele20 = wait30.until(ExpectedConditions.elementToBeClickable(
//      AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"I agree to Bookkaru Terms and Conditions\"]/android.view.ViewGroup")
//)
//		  );
//ele20.click();
//System.out.println(driver.getPageSource());

//driver.findElement(AppiumBy.androidUIAutomator(
//	    "new UiScrollable(new UiSelector().scrollable(true))" +
//	    ".scrollIntoView(new UiSelector().text(\"I agree to Bookkaru Terms and Conditions\"))"
//	));
//
//	WebDriverWait waitTnC = new WebDriverWait(driver, Duration.ofSeconds(10));
//	WebElement checkBox = waitTnC.until(ExpectedConditions.elementToBeClickable(
//	    AppiumBy.androidUIAutomator("new UiSelector().text(\"I agree to Bookkaru Terms and Conditions\")")
//	));
//	checkBox.click();
//
//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
//WebElement ele = wait.until(
//    ExpectedConditions.visibilityOfElementLocated(
//        AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"Agree to proceed\"]")
//    )
//);
//ele.click();
//
//driver.findElement(AppiumBy.androidUIAutomator(
//	    "new UiSelector().text(\"Agree to proceed\")"
//	)).click();

//System.out.println(driver.getPageSource());

//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//WebElement agreeBtn = wait.until(ExpectedConditions.elementToBeClickable(
//    AppiumBy.accessibilityId("Agree to proceed")
//));
//agreeBtn.click();

//WebDriverWait waitProceed = new WebDriverWait(driver, Duration.ofSeconds(20));
//WebElement proceedBtn = waitProceed.until(ExpectedConditions.elementToBeClickable(
//    AppiumBy.androidUIAutomator("new UiSelector().text(\"Agree to proceed\")")
//));
// OR if it has accessibilityId
// AppiumBy.accessibilityId("Agree to proceed")

//proceedBtn.click();

WebDriverWait wait32 = new WebDriverWait(driver, Duration.ofSeconds(20));
WebElement ele23 = wait32.until(ExpectedConditions.elementToBeClickable(
        AppiumBy.xpath("//android.widget.TextView[@text=\"Select Payment Method\"]")
)
		  );
ele23.click();


WebDriverWait wait33 = new WebDriverWait(driver, Duration.ofSeconds(20));
WebElement ele24 = wait33.until(ExpectedConditions.elementToBeClickable(
        AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"Wallet\"]")
)
		  );
ele24.click();




Thread.sleep(5000);
System.out.println("Current Activity: " + driver.currentActivity());
driver.getPageSource(); // Log page source if needed
WebDriverWait wait38 = new WebDriverWait(driver, Duration.ofSeconds(40));

try {
    // Use the most reliable locator
    WebElement payElement = wait38.until(ExpectedConditions.presenceOfElementLocated(
        By.xpath("//android.widget.TextView[contains(@text, 'Pay') and contains(@text, 'Rs.2')]")
    ));
 

    System.out.println("Element found: " + payElement.getText());
    System.out.println("Element bounds: " + payElement.getAttribute("bounds"));
    
//    WebElement payElement2 = wait38.until(ExpectedConditions.presenceOfElementLocated(
//            By.xpath(" //android.widget.TextView[@text=\"Pay 	 Rs.2/-\"]")
//        ));
  
    //
    // If you need to interact with this payment option, look for a parent clickable element
//    WebElement clickableParent = payElement.findElement(By.xpath("./parent::*[@clickable='true']"));
//    clickableParent.click();
    payElement.click(); 
  // payElement2.click();
} catch (Exception e) {
    System.out.println("Element not found. Current page source:");
    System.out.println(driver.getPageSource());
   // takeScreenshot("pay_element_not_found");
}
//WebDriverWait wait35 = new WebDriverWait(driver, Duration.ofSeconds(40));
//WebElement payButton = wait35.until(ExpectedConditions.elementToBeClickable(
//    By.xpath("//*[contains(@content-desc, 'Pay') and contains(@content-desc, 'Rs.1')]")
//));
//payButton.click();

Thread.sleep(5000);

WebDriverWait wait36 = new WebDriverWait(driver, Duration.ofSeconds(20));
WebElement ele27 = wait36.until(ExpectedConditions.elementToBeClickable(
        AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\" Home\"]")
)
		  );
ele27.click();


    driver.quit();
    }
}

