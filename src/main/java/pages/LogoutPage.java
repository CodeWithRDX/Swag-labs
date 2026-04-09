package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
public class LogoutPage {
    WebDriver driver;
    public LogoutPage(WebDriver driver){
        this.driver=driver;
    }
    public void hamclick(){
        WebElement hamBtn = driver.findElement(By.id("react-burger-menu-btn"));
        hamBtn.click();
    }
    public void logout(){
        WebElement logoutbtn = driver.findElement(By.id("logout_sidebar_link"));
        logoutbtn.click();
    }
}
