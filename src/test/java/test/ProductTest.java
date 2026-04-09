package test;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductPage;
import utils.ConfigReader;

public class ProductTest extends BaseTest {
    @Test(groups="prodTest")
    public void prodTest(){
        LoginPage loginPage = new LoginPage(driver);
        String user = ConfigReader.getProperties("user");
        String pass = ConfigReader.getProperties("pass");
        loginPage.login(user, pass);
        ProductPage productPage = new ProductPage(driver);
        Assert.assertTrue(productPage.porductsCount()>=1,"No Products found");
        productPage.addProduct();

    }
}
