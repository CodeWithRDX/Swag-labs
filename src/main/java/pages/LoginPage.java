package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;


public class LoginPage  {
    WebDriver driver ;
    public LoginPage(WebDriver driver){
        this.driver=driver;
    }
    WebElement userInput;
    WebElement passInput;
    WebElement btn ;
    public void login(String user,String pass){
        userInput = driver.findElement(By.id("user-name"));
        passInput = driver.findElement(By.id("password"));
        btn = driver.findElement(By.id("login-button"));
        userInput.sendKeys(user);
        passInput.sendKeys(pass);
        btn.click();
    }
    public boolean validateLoginPage(){
        boolean user = driver.findElement(By.id("user-name")).isDisplayed();
        boolean pass = driver.findElement(By.id("password")).isDisplayed();
        boolean btn = driver.findElement(By.id("login-button")).isDisplayed();

        return user && pass && btn;
    }
}
