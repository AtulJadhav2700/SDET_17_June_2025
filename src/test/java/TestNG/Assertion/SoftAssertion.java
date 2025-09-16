package TestNG.Assertion;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertion {

    @Test
    public void verifyLoginWithValidCredetilas() {

        WebDriver driver = new ChromeDriver();
        driver.navigate().to("https://www.saucedemo.com/");

        WebElement usernametextbox = driver.findElement(By.id("user-name"));
        WebElement Passwordtextbox = driver.findElement(By.id("password"));
        WebElement loginbutton = driver.findElement(By.id("login-button"));

        SoftAssert sf = new SoftAssert();
        sf.assertFalse(usernametextbox.isDisplayed(), "User name should be displsyed in box");
        sf.assertTrue(Passwordtextbox.isDisplayed(), " Password should be displayed in box");
        sf.assertTrue(loginbutton.isDisplayed(), " login button should be dispalyed");

        usernametextbox.sendKeys("standard_user");
        Passwordtextbox.sendKeys("secret_sauce");
        loginbutton.click();

        WebElement ProductElement= driver.findElement(By.xpath("//Span[text()='Products']"));
        WebElement Swagelement= driver.findElement(By.xpath("//div[text()='Swag Labs']"));
        sf.assertTrue(ProductElement.isDisplayed()," Product element should be displayed");
        sf.assertEquals(Swagelement.isDisplayed(),"Swag element", " Product element should be displayed");

        sf.assertAll();
        driver.close();

    }
}
