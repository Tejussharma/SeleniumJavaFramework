package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.myAccountPage;
import utilities.DataProviders;

public class TC003_Login_DataDriven extends BaseClass {

@Test(dataProvider = "LoginData" , dataProviderClass = DataProviders.class, groups = "datadriven")
public void verify_Login(String email , String pwd , String exp_res) throws InterruptedException {
    HomePage home = new HomePage(driver);
    home.goToLoginPage();
    LoginPage login = new LoginPage(driver);
    login.doLogin(email,pwd);
    myAccountPage ac = new myAccountPage(driver);
    boolean status = ac.isMyPageAccountExists();
    if(exp_res.equalsIgnoreCase("Valid")){
        if(status==true){
            ac.DoLogout();
            Assert.assertTrue(true);

        }
        else{
            Assert.assertTrue(false);
        }
    }
    if(exp_res.equalsIgnoreCase("Invalid")){
        if(status==true){
            ac.DoLogout();
            Assert.assertTrue(false);

        }
        else{
            Assert.assertTrue(true);
        }
    }


}

}
