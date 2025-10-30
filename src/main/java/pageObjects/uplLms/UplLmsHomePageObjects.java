package pageObjects.uplLms;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import testBase.TestBase;

public class UplLmsHomePageObjects extends TestBase{

    @FindBy(xpath = "//button[text()='Login']")
    WebElement loginButton;


    //constructor - to use initElement method
    public UplLmsHomePageObjects() {
        PageFactory.initElements(driver, this);
    }

    public void clickLogin() {
        System.out.println(driver);
        loginButton.click();

    }


}

