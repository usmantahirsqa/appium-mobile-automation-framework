package Appium.Appium_Bookkaru_TestScript;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeoutException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.appium.java_client.android.AndroidDriver;
public class TC_002 {
    public static void main(String[] args) throws TimeoutException {
        try {
            DesiredCapabilities caps = new DesiredCapabilities();

            caps.setCapability("platformName", "Android");
            caps.setCapability("appium:deviceName", "R8VXA008YEK"); // from adb devices
            caps.setCapability("appium:automationName", "UiAutomator2");
            caps.setCapability("appium:appPackage", "com.bookkaru");
            caps.setCapability("appium:appActivity", "com.bookkaru.MainActivity");
            caps.setCapability("appium:noReset", true);
            caps.setCapability("appium:fullReset", false);
            caps.setCapability("appium:newCommandTimeout", 3600);
            caps.setCapability("appium:connectHardwareKeyboard", true);

            AndroidDriver driver = new AndroidDriver(
                    new URL("http://127.0.0.1:4723/wd/hub"),
                    caps
            );

            Thread.sleep(5000);
            System.out.println("✅ Existing Bookkaru app launched successfully!");
            
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement allowBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.id("android:id/button2")
             ));
             allowBtn.click();
            
//            WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(20));
//
//            // Wait until element is visible
//            wait1.until(ExpectedConditions.visibilityOfElementLocated(
//                AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"\"]/android.view.ViewGroup")
//            )).click();
//
//            
//            WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(20));
//
//          // Wait until element is visible
//          wait2.until(ExpectedConditions.visibilityOfElementLocated(
//              AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"\"]/android.view.ViewGroup")
//          )).click();
//
//          
//          WebDriverWait wait3 = new WebDriverWait(driver, Duration.ofSeconds(20));
//
//         // Wait until element is visible
//         wait3.until(ExpectedConditions.visibilityOfElementLocated(
//             AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"\"]/android.view.ViewGroup")
//         )).click();
//         
//         
//         WebDriverWait wait4 = new WebDriverWait(driver, Duration.ofSeconds(10));
//         WebElement element = wait4.until(ExpectedConditions.elementToBeClickable(
//                 AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"\"]/android.view.ViewGroup")
//         ));
//         element.click();
//         
         WebDriverWait wait5 = new WebDriverWait(driver, Duration.ofSeconds(10));
         WebElement el = wait5.until(ExpectedConditions.elementToBeClickable(
                 AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\", Flights\"]")
         ));
         el.click();
           
         WebDriverWait wait12 = new WebDriverWait(driver, Duration.ofSeconds(10));
         WebElement element11 = wait12.until(ExpectedConditions.elementToBeClickable(
                 AppiumBy.xpath("(//android.widget.TextView[@text=\"City\"])[1]")
         ));
         element11.click();

         
         WebDriverWait wait6 = new WebDriverWait(driver, Duration.ofSeconds(10));
         WebElement searchBox = wait6.until(
                 ExpectedConditions.elementToBeClickable(
                         AppiumBy.xpath("//android.widget.EditText[@text='City, Airport']")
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
             AppiumBy.xpath("//android.widget.TextView[@text=\"Lahore, Pakistan\"]")
         )).click();
         
         
         WebDriverWait wait13 = new WebDriverWait(driver, Duration.ofSeconds(20));
         WebElement cityElement = wait.until(
        	        ExpectedConditions.elementToBeClickable(
        	                AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\", To, City\"]"))
        	        );
         cityElement.click();
         
         WebDriverWait wait9 = new WebDriverWait(driver, Duration.ofSeconds(10));
         WebElement searchBox1 = wait9.until(
                 ExpectedConditions.elementToBeClickable(
                         AppiumBy.xpath("//android.widget.EditText[@text='City, Airport']")
                 )
         );
        

         // Clear (optional, in case something is pre-filled)
         searchBox1.clear();
         // Type "Hall Road"
         searchBox1.sendKeys("Karachi");

         // Optionally hide the keyboard
         driver.hideKeyboard();

         
         WebDriverWait wait10 = new WebDriverWait(driver, Duration.ofSeconds(20));

         // Wait until element is visible
         wait10.until(ExpectedConditions.visibilityOfElementLocated(
             AppiumBy.xpath("//android.widget.TextView[@text=\"Karachi, Pakistan\"]")
         )).click();
         
         
         WebDriverWait wait11 = new WebDriverWait(driver, Duration.ofSeconds(20));

         // Wait until element is visible
         wait11.until(ExpectedConditions.visibilityOfElementLocated(
             AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\", Departure Date\"]")
         )).click();
      
         

         // Wait until element is visible
         wait11.until(ExpectedConditions.visibilityOfElementLocated(
             AppiumBy.xpath("//android.widget.TextView[@text=\"8\"]")
         )).click();
         Thread.sleep(3000);  
         wait11.until(ExpectedConditions.visibilityOfElementLocated(
                 AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"Search\"]")
             )).click();
Thread.sleep(5000);         




  
  
  
  
//  WebDriverWait wait17 = new WebDriverWait(driver, Duration.ofSeconds(20));
//  WebElement element5 = wait17.until(ExpectedConditions.elementToBeClickable(
//          AppiumBy.xpath("//android.widget.EditText[@resource-id=\"text-input-outlined\" and @text=\"Email\"]")
//  ));
//  element5.click();
//
//  
 
		  
  wait10.until(ExpectedConditions.visibilityOfElementLocated(
	      AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"PIA, PK 303, Refundable, 11:45, LHE, 08 Oct, 1h 45m, Direct, 13:30, KHI, 08 Oct, PKR 30260\"]")
	  )).click();
  
  
  
  
  WebElement fareOption = wait.until(
	        ExpectedConditions.elementToBeClickable(
	                AppiumBy.xpath("//android.view.ViewGroup[contains(@content-desc, 'Standard')]")
	        )
	);
	fareOption.click();
//  
//  WebDriverWait wait18 = new WebDriverWait(driver, Duration.ofSeconds(20));
//
//  WebElement EmailField = wait18.until(
//		    ExpectedConditions.elementToBeClickable(
//	        AppiumBy.xpath("//android.widget.EditText[@resource-id=\"text-input-outlined\" and @text=\"Email\"]")
//		    )
//		);
//  EmailField.click();
//  
//   wait18.until(
//		    ExpectedConditions.elementToBeClickable(
//	        AppiumBy.xpath("//android.widget.EditText[@resource-id=\"text-input-outlined\" and @text=\"Email\"]")
//		    )
//		);
//		EmailField.sendKeys("usmantahirsqa@gmail.com");
////
////		
////
//		  WebDriverWait wait20 = new WebDriverWait(driver, Duration.ofSeconds(20));
//		  WebElement element10 = wait20.until(ExpectedConditions.elementToBeClickable(
//		          AppiumBy.xpath("//android.widget.EditText[@resource-id=\"text-input-outlined\" and @text=\"Password\"]")
//		  ));
//	  element10.click();
////
//	  WebDriverWait wait19 = new WebDriverWait(driver, Duration.ofSeconds(20));
//
// WebElement passwordField = wait19.until(
//		    ExpectedConditions.elementToBeClickable(
//		        AppiumBy.xpath("//android.widget.EditText[@resource-id=\"text-input-outlined\" and @text=\"Password\"]")
//		    )
//		);
//		passwordField.sendKeys("Password@123");
//
////  // Optionally hide the keyboard
//		  WebDriverWait wait40 = new WebDriverWait(driver, Duration.ofSeconds(20));
//
//		  WebElement signInButton = wait40.until(
//				    ExpectedConditions.elementToBeClickable(
//				        AppiumBy.xpath("//android.widget.TextView[@text=\"Sign In\"]")
//				    )
//				);
//				
//	  signInButton.click();
  
	  
//wait10.until(ExpectedConditions.visibilityOfElementLocated(
//      AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"PIA, PK 303, Refundable, 11:45, LHE, 08 Oct, 1h 45m, Direct, 13:30, KHI, 08 Oct, PKR 27460\"]")
//  )).click();




//WebDriverWait wait21 = new WebDriverWait(driver, Duration.ofSeconds(20));
//WebElement element9 = wait21.until(ExpectedConditions.elementToBeClickable(
//      AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"Standard, 󱖋Check in Baggage:, 20 KG (1 Piece), for each Adult & Child., 󱒔Cabin Baggage:, 7 KG (1 Piece), PKR 27460\"]")
//));


//fareOption.click();

	  
//  WebDriverWait wait22 = new WebDriverWait(driver, Duration.ofSeconds(20));
//  WebElement ele11 = wait22.until(ExpectedConditions.elementToBeClickable(
//          AppiumBy.xpath("(//android.widget.TextView[@text=\"\"])[2]")
//  )
//		  );
//  ele11.click();
//  
//  
//  
//  WebDriverWait wait23 = new WebDriverWait(driver, Duration.ofSeconds(20));
//  WebElement ele12 = wait23.until(ExpectedConditions.elementToBeClickable(
//          AppiumBy.xpath("//android.widget.TextView[@text=\"Next\"]")
//  )
//		  );
//  ele12.click();
  
 
//WebDriverWait wait22 = new WebDriverWait(driver, Duration.ofSeconds(20));
//WebElement ele11 = wait22.until(ExpectedConditions.elementToBeClickable(
//      AppiumBy.xpath("(//android.widget.TextView[@text=\"\"])[2]")
//)
//	  );
//ele11.click();
  
  
  
  
  
  
  WebDriverWait wait26 = new WebDriverWait(driver, Duration.ofSeconds(20));
  WebElement ele15 = wait26.until(ExpectedConditions.elementToBeClickable(
          AppiumBy.xpath("(//android.widget.TextView[@text=\"Name Title\"])[2]")
  )
		  );
  ele15.click();
  
  

  WebDriverWait wait27 = new WebDriverWait(driver, Duration.ofSeconds(20));
  WebElement element17 = wait27.until(ExpectedConditions.elementToBeClickable(
          AppiumBy.xpath("//android.widget.TextView[@text=\"Mr\"]")
  ));
  element17.click();

  WebDriverWait wait28 = new WebDriverWait(driver, Duration.ofSeconds(20));

WebElement fullNameField = wait28.until(
    ExpectedConditions.elementToBeClickable(
        AppiumBy.xpath("//android.widget.EditText[@text=\"First Name\"]")
    )
);
fullNameField.sendKeys("Muhammad Usman");


WebElement lastNameField = wait28.until(
	    ExpectedConditions.elementToBeClickable(
	        AppiumBy.xpath("//android.widget.EditText[@text=\"Last Name\"]")
	    )
	);
	lastNameField.sendKeys("Tahir");
  

//WebDriverWait wait281 = new WebDriverWait(driver, Duration.ofSeconds(20));
//WebElement element18 = wait281.until(ExpectedConditions.elementToBeClickable(
//        AppiumBy.xpath("//android.widget.EditText[@text=\"CNIC\"]")
//));
//element18.click();

WebDriverWait wait29 = new WebDriverWait(driver, Duration.ofSeconds(20));

WebElement cnicField = wait29.until(
  ExpectedConditions.elementToBeClickable(
      AppiumBy.xpath("//android.widget.EditText[@text=\"CNIC\"]")
  )
);
cnicField.sendKeys("3520266422421");

//driver.hideKeyboard();
  
//try {
//    WebElement element10 = driver.findElement(By.xpath("//android.widget.TextView[@text='Select Expiry Date']"));
//    element10.click();
//} catch (NoSuchElementException e) {
//    // If not found, scroll down and try again
//    driver.findElement(new AppiumBy.ByAndroidUIAutomator(
//        "new UiScrollable(new UiSelector().scrollable(true))" +
//        ".scrollIntoView(new UiSelector().text(\"Select Expiry Date\"))"
//    )).click();
//}


//WebElement element111 = driver.findElement(AppiumBy.androidUIAutomator(
//	    "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"Select Expiry Date\"));"
//	));
//	element111.click();
;
WebDriverWait wait31 = new WebDriverWait(driver, Duration.ofSeconds(20));
//WebElement ele22 = wait31.until(ExpectedConditions.elementToBeClickable(
//        AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"Select Expiry Date\"]")
//)
//		  );
//ele22.click();

//WebElement ele102 = wait31.until(ExpectedConditions.elementToBeClickable(
//        AppiumBy.xpath("//android.widget.TextView[@text=\"Select Expiry Date\"]")
//)
//		  );
//ele102.click();
//
//WebDriverWait wait192 = new WebDriverWait(driver, Duration.ofSeconds(30));
//WebElement dateElement = wait192.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.TextView[@text='9']")));
//dateElement.click();


//try {
//	
//    WebDriverWait wait911 = new WebDriverWait(driver, Duration.ofSeconds(20));
//
//	WebElement ele101 = wait911.until(ExpectedConditions.elementToBeClickable(
//  AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"Select Expiry Date\"]")
//)
//	  );
//ele101.click();
//    // Wait and click "9"
//    WebDriverWait wait9111 = new WebDriverWait(driver, Duration.ofSeconds(20));
//    WebElement dateElement = wait9111.until(ExpectedConditions.visibilityOfElementLocated(
//        By.xpath("//android.widget.TextView[@text='9']")));
//    dateElement.click();
//
//} catch (Exception e) {
//    System.out.println("Element not found or not scrollable: " + e.getMessage());
//}
//
//try {
//    // Try different scroll containers
//    String[] scrollContainers = {
//        "new UiScrollable(new UiSelector().scrollable(true))",
//        "new UiScrollable(new UiSelector().className(\"android.widget.ScrollView\"))",
//        "new UiScrollable(new UiSelector().className(\"android.widget.ListView\"))",
//        "new UiScrollable(new UiSelector().className(\"androidx.recyclerview.widget.RecyclerView\"))"
//    };
//    
//    for (String container : scrollContainers) {
//        try {
//            driver.findElement(AppiumBy.androidUIAutomator(
//                container + ".scrollIntoView(new UiSelector().text(\"Select Expiry Date\"))"
//            ));
//            
//            // Wait and click
//            WebElement expiryField = wait.until(ExpectedConditions.elementToBeClickable(
//                AppiumBy.xpath("//android.widget.EditText[@text='Select Expiry Date']")));
//            expiryField.click();
//            return;
//            
//        } catch (Exception e) {
//            continue; // Try next container
//        }
//    }
//    
//} catch (Exception e) {
//    System.out.println("Could not scroll to Expiry Date field: " + e.getMessage());
//}

//WebDriverWait wait35 = new WebDriverWait(driver, Duration.ofSeconds(20));

//WebElement dateofbirthField = wait35.until(
//  ExpectedConditions.elementToBeClickable(
//      AppiumBy.xpath("//android.widget.EditText[@text=\"Select Date of Birth\"]")
//  )
//);
//dateofbirthField.sendKeys("2013/10/01");


//try {
//    WebElement element = driver.findElement(By.xpath("//android.widget.TextView[@text='Select Date Of Birth']"));
//    element.click();
//} catch (NoSuchElementException e) {
//    // If not found, scroll down and try again
//    driver.findElement(new AppiumBy.ByAndroidUIAutomator(
//        "new UiScrollable(new UiSelector().scrollable(true))" +
//        ".scrollIntoView(new UiSelector().text(\"Select Date Of Birth\"))"
//    )).click();
//}


try {
    boolean found = false;

    // Try scrolling up to 6 times
    for (int i = 0; i < 6; i++) {
        try {
            // Try to find by accessibility id first
            WebElement expiry = driver.findElement(AppiumBy.accessibilityId("Select Expiry Date"));
            expiry.click();
            System.out.println("✅ Found and clicked 'Select Expiry Date' using accessibility id");
            found = true;
            break;
        } catch (Exception e1) {
            try {
                // Try by text (XPath)
                WebElement expiry = driver.findElement(By.xpath("//android.widget.TextView[@text='Select Expiry Date']"));
                expiry.click();
                System.out.println("✅ Found and clicked 'Select Expiry Date' using XPath");
                found = true;
                break;
            } catch (Exception e2) {
                // Scroll down if not visible
                scrollDown(driver); // <-- make sure this method is added below
                Thread.sleep(1000);
            }
        }
    }

    if (found) {
        // Rename 'wait' to avoid duplication
        WebDriverWait localWait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement date = localWait.until(
            ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.TextView[@text='9']"))
        );
        date.click();
        System.out.println("✅ Date '9' clicked successfully");
    } else {
        System.out.println("❌ Could not find 'Select Expiry Date' even after scrolling");
    }

} catch (Exception e) {
    System.out.println("⚠️ Error clicking expiry date: " + e.getMessage());
}




//WebElement ele11 = wait10.until(ExpectedConditions.elementToBeClickable(
//        AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"Select Expiry Date\"]")
//)
//		  );
//ele11.click();

WebElement ele24 = wait10.until(ExpectedConditions.elementToBeClickable(
        AppiumBy.xpath("//android.widget.TextView[@text=\"9\"]")
)
		  );
ele24.click();


WebElement ele101 = wait10.until(ExpectedConditions.elementToBeClickable(
        AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"Select Date Of Birth\"]")
)
		  );
ele101.click();

//WebElement ele102 = wait31.until(ExpectedConditions.elementToBeClickable(
//        AppiumBy.xpath("//android.widget.TextView[@text=\"Select Date of Birth\"]")
//)
//		  );
//ele102.click();
//WebElement element10 = driver.findElement(AppiumBy.androidUIAutomator(
//	    "new UiScrollable(new UiSelector().scrollable(true))" +
//	    ".scrollIntoView(new UiSelector().text(\"Select Date Of Birth\"))"
//	));
//
//	element10.click();

WebElement ele25 = wait10.until(ExpectedConditions.elementToBeClickable(
        AppiumBy.xpath("//android.widget.TextView[@text=\"1\"]")
)
		  );
ele25.click();






WebDriverWait wait100 = new WebDriverWait(driver, Duration.ofSeconds(20));
WebElement ele1000 = wait100.until(ExpectedConditions.elementToBeClickable(
        AppiumBy.xpath("//android.widget.TextView[@text=\"Check out\"]")
)
		  );
ele1000.click();


WebDriverWait wait102 = new WebDriverWait(driver, Duration.ofSeconds(20));
WebElement ele1050 = wait102.until(ExpectedConditions.elementToBeClickable(
        AppiumBy.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[3]/android.view.ViewGroup/android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]")
)
		  );
ele1050.click();


WebDriverWait wait105 = new WebDriverWait(driver, Duration.ofSeconds(20));
WebElement ele110 = wait105.until(ExpectedConditions.elementToBeClickable(
        AppiumBy.xpath("//android.widget.TextView[@text=\"\"]")
)
		  );
ele110.click();


WebDriverWait wait111 = new WebDriverWait(driver, Duration.ofSeconds(20));
WebElement ele111 = wait111.until(ExpectedConditions.elementToBeClickable(
        AppiumBy.xpath("//android.widget.Button[@resource-id=\"android:id/button1\"]")
)
		  );
ele111.click();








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

//WebDriverWait wait32 = new WebDriverWait(driver, Duration.ofSeconds(20));
//WebElement ele23 = wait32.until(ExpectedConditions.elementToBeClickable(
//        AppiumBy.xpath("//android.widget.TextView[@text=\"Select Payment Method\"]")
//)
//		  );
//ele23.click();
//
//
//WebDriverWait wait33 = new WebDriverWait(driver, Duration.ofSeconds(20));
//WebElement ele24 = wait33.until(ExpectedConditions.elementToBeClickable(
//        AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"Wallet\"]")
//)
//		  );
//ele24.click();
//


         System.out.println("Function Performed Successfully");
         driver.quit();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

	private static void scrollDown(AndroidDriver driver) {
		// TODO Auto-generated method stub
		 try {
		        JavascriptExecutor js = (JavascriptExecutor) driver;
		        Map<String, Object> params = new HashMap<>();
		        params.put("left", 100);
		        params.put("top", 500);
		        params.put("width", 600);
		        params.put("height", 1000);
		        params.put("direction", "down");
		        params.put("percent", 0.8);
		        js.executeScript("mobile: scrollGesture", params);
		        System.out.println("⬇️ Scrolled down...");
		    } catch (Exception e) {
		        System.out.println("⚠️ Scroll failed: " + e.getMessage());
		    }
	}

	
}

