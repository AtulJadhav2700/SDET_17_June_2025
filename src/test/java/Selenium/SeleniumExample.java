package Selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SeleniumExample {
    public static void main(String[] args) {

       /*WebDriver driver=new ChromeDriver();
        driver.get("https://account.box.com/login");
        driver.manage().window().maximize();
        //driver.close();*/

        ChromeOptions options=new ChromeOptions();
        options.addArguments("--incognito");
        //options.addArguments("--headless");
        options.setAcceptInsecureCerts(true);

        WebDriver driver=new ChromeDriver(options);
        driver.get("https://account.box.com/login");

        driver.manage().window().maximize();
        //driver.close();
    }
}
