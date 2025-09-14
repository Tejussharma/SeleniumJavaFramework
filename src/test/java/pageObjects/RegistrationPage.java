package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class RegistrationPage extends basePage {

    public RegistrationPage(WebDriver driver){
        super(driver);
    }

    @FindBy(how= How.XPATH, using = "//input[@id='input-firstname']")
    WebElement firstName;

    @FindBy(how= How.XPATH, using = "//input[@id='input-lastname']")
    WebElement lastName;

    @FindBy(how= How.XPATH, using = "//input[@id='input-email']")
    WebElement email;

    @FindBy(how= How.XPATH, using = "//input[@id='input-password']")
    WebElement password;

    @FindBy(how= How.XPATH, using = "//input[@value='Continue']")
    WebElement continueBtn;

    @FindBy(how= How.XPATH, using = "//input[@id='input-telephone']")
    WebElement telephone;

    @FindBy(how= How.XPATH, using = "//input[@id='input-confirm']")
    WebElement passwordCnfm;

    @FindBy(how= How.XPATH, using = "//h1[normalize-space()='Your Account Has Been Created!']")
    WebElement confirmationMsg;

    @FindBy(how = How.XPATH , using = "//input[@name='agree']")
    WebElement agreeTNC;

    public void setFirstName(String fn){
        firstName.sendKeys(fn);
    }
    public void setLastName(String ln){
        lastName.sendKeys(ln);
    }
    public void setEmail(String em){
        email.sendKeys(em);
    }
    public void setPassword(String pwd){
        password.sendKeys(pwd);
    }
    public void setPasswordCnfm(String pwdcnfm){
        passwordCnfm.sendKeys(pwdcnfm);
    }
    public void setTelephone(String pwd){
        telephone.sendKeys(pwd);
    }
    public void clickContinue(){
        continueBtn.click();

    }
    public String getConfirmationMsg(){
        try {
          return  confirmationMsg.getText();
        }
        catch (Exception e)
        {
            return (e.getMessage());
        }        }

    public void setAgreeTNC(){
        agreeTNC.click();
    }
    }









