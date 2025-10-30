package pageObjects.uplLms;

import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import reusableComponents.CommonConstants;
import testBase.TestBase;

public class UplLmsLoginPageObjects extends TestBase {
    WebDriverWait wait;

    @FindBy (id = "email")
    WebElement email;

    @FindBy(id = "password")
    WebElement password;

    @FindBy(css = "button[title=\"Submit the form\"]")
    WebElement login;



    //constructor - to use initElement method
    public UplLmsLoginPageObjects() {
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(CommonConstants.TIMEOUT));
    }


    public void enterEmail(String emailId){
        wait.until(ExpectedConditions.visibilityOf(email)).sendKeys(emailId);
    }

    public void enterPassword(String passwordText){
        wait.until(ExpectedConditions.visibilityOf(password)).sendKeys(passwordText);
    }

    public void clickLogin(){
        wait.until(ExpectedConditions.elementToBeClickable(login)).click();
    }

    public void completeLogin(HashMap<String, String> testData) throws Exception {
        enterEmail(testData.get(CommonConstants.USERNAME));
        enterPassword(testData.get(CommonConstants.PASSWORD));
        clickLogin();
    }

}
