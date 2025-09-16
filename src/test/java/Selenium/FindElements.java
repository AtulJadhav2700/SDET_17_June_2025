package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.List;

public class FindElements {
    public static void main(String[] args) {

        ChromeOptions options=new ChromeOptions();
        options.addArguments("--incognito");
        options.setAcceptInsecureCerts(true);

        WebDriver driver=new ChromeDriver(options);
        driver.get("https://account.box.com/login");
        driver.manage().window().maximize();

       /* //find element
        WebElement element= driver.findElement(By.id("login-email"));
        element.sendKeys("atul.jadhav04@ge.com"); */

        List<WebElement> allelements = driver.findElements(By.tagName("Input"));
        System.out.println(allelements.size());

        for(WebElement e: allelements){
            System.out.println(e);
        }
    }
}
