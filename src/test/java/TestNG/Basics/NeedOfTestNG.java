package TestNG.Basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class NeedOfTestNG {

    @Test
    public void myFirstTestNgScript() throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.navigate().to("https://account.box.com/login");
        driver.manage().window().maximize();
        //driver.close();
    }

    @Test
    public void myFirstTestNgScript2() throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.navigate().to("https://www.flipkart.com/");
        driver.manage().window().maximize();
    }

    @Test
    public static void test() throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.navigate().to("https://miro.com/");
        driver.manage().window().maximize();
    }
}
