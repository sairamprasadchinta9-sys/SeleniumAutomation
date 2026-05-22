package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    LoginPage loginPage;

    @Test
    public void testLogin() throws InterruptedException {
        loginPage = new LoginPage(driver);
        loginPage.enterUserName("admin@yourstore.com");
        loginPage.enterUserName("admin");
        loginPage.clickLogin();
        System.out.println("Title of Login Page:- "+driver.getTitle());
        Assert.assertEquals(driver.getTitle(), "nopCommerce demo store. Login");
    }


}
