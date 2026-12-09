package Utilities;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestResult;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import java.io.File;

// Reusable Android gestures shared by all page objects.
public class AndroidActions {
    // Scroll until an element with the given text is visible (UiScrollable), then tap it.
    public void scrollAction(AndroidDriver driver,String text) {
        driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(new " +
                "UiSelector().text(\"" + text + "\"))")).click();
    }

    // Long-press an element for 2 seconds using the UiAutomator2 "mobile: longClickGesture" command.
    public void longPressAction(AndroidDriver driver, WebElement Press){
        ((JavascriptExecutor)driver).executeScript("mobile: longClickGesture",
                ImmutableMap.of("elementId", ((RemoteWebElement)Press).getId(), "duration",
                        2000));
    }

}



