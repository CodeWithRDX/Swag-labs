package test;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.LoginPage;
import pages.LogoutPage;
import pages.ProductPage;
import utils.ConfigReader;

import java.time.Duration;

public class LoginTest extends BaseTest  {
    @Test
    public void validLoginTest(){
        LoginPage loginPage = new LoginPage(driver);
        String user = ConfigReader.getProperties("user");
        String pass = ConfigReader.getProperties("pass");
        loginPage.login(user, pass);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("inventory"));
        ProductPage prod  = new ProductPage(driver);
        Assert.assertEquals(prod.ProductLogo(), "Swag Labs");
        LogoutPage logoutPage = new LogoutPage(driver);
        logoutPage.hamclick();
        WebElement logoutBtn = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("logout_sidebar_link"))
        );
        Assert.assertTrue(logoutBtn.isDisplayed());

        logoutPage.logout();

        Assert.assertTrue(loginPage.validateLoginPage());
    }
    @Test
    public void invalidLoginTest(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("user","pass");
        String curr_url = driver.getCurrentUrl();
        Assert.assertFalse(curr_url.contains("inventory"),"Login Failed");
    }
}
