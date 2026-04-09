package test;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import pages.LogoutPage;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;
import pages.LoginPage;
import pages.ProductPage;

import java.time.Duration;


public class LogoutTest extends BaseTest {
    @Test
    public void logoutTest(){
        LoginTest loginTest = new LoginTest();
        loginTest.validLoginTest();
        LogoutPage logoutPage = new LogoutPage(driver);
        logoutPage.hamclick();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("inventory"));
        ProductPage prod  = new ProductPage(driver);
        Assert.assertEquals(prod.ProductLogo(), "Swag Labs");
        logoutPage.hamclick();
        WebElement logoutBtn = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("logout_sidebar_link"))
        );
        Assert.assertTrue(logoutBtn.isDisplayed());
        logoutPage.logout();
        LoginPage loginPage = new LoginPage(driver);

        Assert.assertTrue(loginPage.validateLoginPage());
    }
}
