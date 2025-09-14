package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class LoginPage extends basePage {

    public LoginPage(WebDriver driver){
        super(driver);
    }


    @FindBy(xpath="//input[@id='input-email']") public WebElement eMailAddress;
    @FindBy(xpath="//input[@id='input-password']") public WebElement password;
    @FindBy(xpath="//input[@value='Login']") public WebElement loginBtn;

    public void doLogin(String un, String pwd){
        eMailAddress.sendKeys(un);
        password.sendKeys(pwd);
        loginBtn.click();
    }


}
