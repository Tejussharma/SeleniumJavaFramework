package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends basePage {


    public HomePage(WebDriver driver){
            super(driver);
    }

    @FindBy(how = How.XPATH , using = "//span[normalize-space()='My Account']")
    WebElement MyAccountBtn;

    @FindBy(how = How.XPATH , using = "//a[normalize-space()='Register']")
    WebElement RegisterBtn;

    @FindBy(how = How.XPATH , using = "(//a[normalize-space()='Login'])[1]")
    WebElement LoginBtn;

    public void goToRegisterPage() throws InterruptedException {
        MyAccountBtn.click();
        Thread.sleep(2000);
        RegisterBtn.click();
    }

    public void goToLoginPage() throws InterruptedException {
        MyAccountBtn.click();
        Thread.sleep(2000);
        LoginBtn.click();
    }



}
