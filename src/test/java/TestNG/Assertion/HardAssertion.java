package TestNG.Assertion;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.sql.Driver;

public class HardAssertion {

    @Test
    public void verifyLoginWithValidCredetilas(){

        WebDriver driver=new ChromeDriver();
        driver.navigate().to("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        WebElement ProductElement= driver.findElement(By.xpath("//Span[text()='Products']"));
        WebElement Swagelement= driver.findElement(By.xpath("//div[text()='Swag Labs']"));

        Assert.assertTrue(ProductElement.isDisplayed(), "Product element should be displayed");
         Assert.assertEquals(Swagelement.isDisplayed(), "Swag element", "Swag element should be displsyed");
        driver.close();


    }

}
