package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class myAccountPage extends basePage{

   public myAccountPage(WebDriver driver){
       super(driver);
   }

    @FindBy(xpath="//h2[normalize-space()='My Account']")
    public WebElement myAccountheading;



    @FindBy(xpath="//a[@class='list-group-item'][normalize-space()='Logout']")
    public WebElement logout;

   public boolean isMyPageAccountExists(){
       try {
           return myAccountheading.isDisplayed();
       } catch (Exception e) {
           return false;
       }
   }

   public void DoLogout(){
       logout.click();
   }
}
