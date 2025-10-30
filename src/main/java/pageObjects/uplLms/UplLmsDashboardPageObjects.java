package pageObjects.uplLms;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import reusableComponents.CommonConstants;
import reusableComponents.CommonMethods;
import testBase.TestBase;

import java.time.Duration;

public class UplLmsDashboardPageObjects extends TestBase{
    WebDriverWait wait;

    @FindBy(css = "[class=\"user-profile-name\"]")
    WebElement userNameHeader;

    //constructor - to use initElement method
    public UplLmsDashboardPageObjects() {
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(CommonConstants.TIMEOUT));
    }

    public String getUserNameHeaderText() {
        WebElement element = wait.until(ExpectedConditions.visibilityOf(userNameHeader));
        return commonMethods.getElementText(element);


    }


}

