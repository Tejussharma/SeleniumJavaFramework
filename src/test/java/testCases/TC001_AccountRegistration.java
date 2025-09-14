package testCases;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.RegistrationPage;

import java.time.Duration;

public class TC001_AccountRegistration extends BaseClass {



    @Test(groups = {"regression","master"})
    public void verify_acc_Reg() throws InterruptedException {

            logger.info("****starting TC001****");
            HomePage home = new HomePage(driver);
            RegistrationPage register = new RegistrationPage(driver);
            home.goToRegisterPage();
            logger.info("** Going to Register Page**");
            register.setFirstName(randomString());
            register.setLastName(randomString());
            register.setEmail(randomString() + "@gmail.com");
            register.setTelephone(randomNum());
            String pwd = randomAlphanumeric();
            register.setPassword(pwd);
            register.setPasswordCnfm(pwd);
            register.setAgreeTNC();
            logger.info("***provide all info***");
            register.clickContinue();
            logger.info("** Clicked on continue button**");
            String cnfMsg = register.getConfirmationMsg();
            System.out.println(cnfMsg);
            if(cnfMsg.equals("Your Account Has Been Created!")){
                Assert.assertTrue(true);
            }
            else{
                logger.error("Test Failed");
                Assert.fail();
            }
           // Assert.assertEquals(cnfMsg, "Your Account Has Been Created!");



        logger.info("***Finished TC001***");

    }





}
