import Utilities.AndroidActions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidBy;
import io.appium.java_client.pagefactory.AndroidFindAll;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import static org.openqa.selenium.support.PageFactory.initElements;

// Page object for the app's first screen: the customer details form.
public class FormPage extends AndroidActions{
    AndroidDriver driver;
    public FormPage(AndroidDriver driver){
        this.driver = driver;
        // Bind the @AndroidFindBy fields below to elements on the current screen.
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(id="com.androidsample.generalstore:id/toolbar_title")
    public WebElement formTitleBar;

    @AndroidBy(id= "com.androidsample.generalstore:id/appbar_btn_cart")
    private WebElement nameField;

    // Type the customer name, then hide the keyboard so it doesn't cover other fields.
    public void setNameField(String name){
        nameField.sendKeys(name);
        driver.hideKeyboard();
    }

    @AndroidFindBy (xpath = "//android.widget.RadioButton[@text = 'Female']")
    private WebElement radioButton;

    public void setGender(){
        radioButton.click();
    }

    // Country spinner.
    @AndroidFindBy(id = "android:id/text1")
    private WebElement dropDown;

    // Open the country spinner and scroll to "Afghanistan" to select it.
    public void setCountry() throws InterruptedException {
        dropDown.click();
        Thread.sleep(2000);
        scrollAction(driver,"Afghanistan");

    }

    @AndroidFindBy(id = "com.androidsample.generalstore:id/btnLetsShop")
    private WebElement clickLetShop;

    public void clickLetShopButton(){
        clickLetShop.click();

    }
}
