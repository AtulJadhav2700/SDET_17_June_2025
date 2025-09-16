package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class FindElement {
    public static void main(String[] args) throws InterruptedException {

        ChromeOptions options=new ChromeOptions();
        options.addArguments("--incognito");
        options.setAcceptInsecureCerts(true);

        WebDriver driver=new ChromeDriver(options);
        driver.get("https://app.smartsheet.com/home");
        driver.manage().window().maximize();

        //find element()

       WebElement element= driver.findElement(By.id("loginEmail"));

       element.sendKeys("atulmjadhav27@gmail.com");// send keys method to user data fetch in respected location
        //Thread.sleep(2000);

       driver.findElement(By.id("formControl")).click();
       //Thread.sleep(2000);
       driver.findElement(By.className("emailPasswordOption")).click();
       //Thread.sleep(2000);
       driver.findElement(By.id("loginPassword")).sendKeys("Atul@517171");
       driver.findElement(By.id("formControl")).click();

    }
}
