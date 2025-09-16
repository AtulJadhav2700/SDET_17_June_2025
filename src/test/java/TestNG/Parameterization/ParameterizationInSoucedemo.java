package TestNG.Parameterization;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParameterizationInSoucedemo {

    @Parameters({"username", "Password"})
    @Test
    public void parametirationsoucedemologin(String username, String Password){
        WebDriver driver=new ChromeDriver();
        driver.navigate().to("https://www.saucedemo.com/");

        WebElement usernametextbox = driver.findElement(By.id("user-name"));
        WebElement Passwordtextbox = driver.findElement(By.id("password"));
        WebElement loginbutton = driver.findElement(By.id("login-button"));

        usernametextbox.sendKeys(username);
        Passwordtextbox.sendKeys(Password);
        loginbutton.click();

        

    }
}
