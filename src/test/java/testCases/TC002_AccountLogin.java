package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.myAccountPage;

public class TC002_AccountLogin extends BaseClass{

    @Test(groups = {"sanity","master"})
    public void verify_login() throws InterruptedException {
        logger.info("**Starting TC002 Login Test***");
        HomePage home = new HomePage(driver);
        home.goToLoginPage();
        logger.info("**Clicked on LoginPage***");
        LoginPage login = new LoginPage(driver);
        login.doLogin(p.getProperty("email"),p.getProperty("password"));
        logger.info("** Just Logged in**");
        myAccountPage accountPage = new myAccountPage(driver);
        boolean status = accountPage.isMyPageAccountExists();
        accountPage.DoLogout();
        Assert.assertEquals(status,true,"Login failed");

    }
}
