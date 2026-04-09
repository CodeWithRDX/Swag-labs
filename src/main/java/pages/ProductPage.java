package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;

public class ProductPage {
    WebDriver driver;
    public ProductPage(WebDriver driver){
        this.driver =driver;
    }
    public String ProductLogo(){
        WebElement logo = driver.findElement(By.className("app_logo"));
        return logo.getText();
    }
    public String ProductSection(){
        WebElement prod = driver.findElement(By.className("title"));
        return prod.getText();
    }
    public int porductsCount(){
        ArrayList<WebElement> products = new ArrayList<>(driver.findElements(By.className("inventory_item")));
        return products.size();
    }
    public void addProduct(){
        ArrayList<WebElement> productsbtns = new ArrayList<>(driver.findElements(By.xpath("//*[@class=\"btn btn_primary btn_small btn_inventory \"]")));
        System.out.println(productsbtns.size());
    }


}
