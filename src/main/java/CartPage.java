import Utilities.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

// Page object for the cart screen: terms dialog, email opt-in checkbox and purchase button.
public class CartPage extends AndroidActions {
    AndroidDriver driver;
    public CartPage(AndroidDriver driver){
        this.driver = driver;
        // Bind the @AndroidFindBy fields below to elements on the current screen.
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    // Used as a "cart screen loaded" check; points at the proceed button.
    @AndroidFindBy(id = "com.androidsample.generalstore:id/btnProceed")
    public WebElement cartTitleBar;

    // "Terms of conditions" link that opens a dialog on long press.
    @AndroidFindBy(id = "com.androidsample.generalstore:id/termsButton")
    private WebElement Press;

    // Positive button that closes the terms dialog.
    @AndroidFindBy(id = "android:id/button1")
    private WebElement closeButton;

    @AndroidFindBy (className = "android.widget.CheckBox")
    private WebElement emailCheckbox;

    @AndroidFindBy (id = "com.androidsample.generalstore:id/btnProceed")
    private WebElement proceedButton;

    // Long-press the terms link to open the terms dialog.
    public void longPress(){
        longPressAction(driver,Press);
    }

    public void closeBtn(){
        closeButton.click();
    }

    public void checkBox(){
        emailCheckbox.click();
    }

    public void proceedBtn(){
        proceedButton.click();
    }

}
