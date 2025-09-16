package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class LocatorsInSelenium {

    public static void main(String[] args) {

        ChromeOptions options=new ChromeOptions();
        options.addArguments("--incognito");
        options.setAcceptInsecureCerts(true);

        WebDriver driver=new ChromeDriver(options);
        driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
        driver.manage().window().maximize();

        //Id lpcators
        //driver.findElement(By.id("login1")).sendKeys("Atul.jadhav");

        //ClassName
        //driver.findElement(By.className("email-input")).sendKeys("Atul.jadhav");

        //Name locators
        //driver.findElement(By.name("login")).sendKeys("Atul.jadhav");

        //linkText
        driver.findElement(By.linkText("Forgot password?")).click();

        //PartialText locator
        //driver.findElement(By.partialLinkText("password")).click();
    }
}
