import Utilities.AndroidActions;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import javax.swing.*;

// Page object for the product catalogue screen.
public class ProductPage extends AndroidActions {
    AndroidDriver driver;
    public ProductPage(AndroidDriver driver){
        this.driver = driver;
        // Bind the @AndroidFindBy fields below to elements on the current screen.
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    @AndroidFindBy(id = "com.androidsample.generalstore:id/toolbar_title")
    public WebElement productTitleBar;

    @AndroidFindBy (id = "com.androidsample.generalstore:id/appbar_btn_cart")
    private WebElement clickCartButton;

    public void clickCart(){
        clickCartButton.click();
    }

    // Scroll to "Jordan 6 Rings" and tap its "Add to cart" button.
    public void scrollTOProduct(){
        scrollAction(driver,"Jordan 6 Rings");

        // Names and add-to-cart buttons share list indexes, so match by name and click the same index.
        int productCount = driver.findElements(By.id("com.androidsample.generalstore:id/productName")).size();
        for (int i=0; i<productCount; i++){
            String productName =
                    driver.findElements(By.id("com.androidsample.generalstore:id/productName")).get(i).getText();
            if (productName.equalsIgnoreCase("Jordan 6 Rings")){
                driver.findElements(By.id("com.androidsample.generalstore:id/productAddCart")).get(i).click();
            }
        }
    }


}
