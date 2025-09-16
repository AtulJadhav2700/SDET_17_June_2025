package Selenium;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;

public class Screenshot {

    public static void main(String[] args) throws IOException {

        WebDriver driver=new ChromeDriver();
        driver.navigate().to("https://www.box.com/en-gb/home?url_redirect=direct");

        File f=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
       // FileHandler.copy(f,new File("C:\\Users\\DELL\\Pictures\\Screenshots"));
        FileHandler.copy(f, new File("C:\\Users\\DELL\\Pictures\\Saved Pictures/Screenshot 2025-07-03 190516.png"));
        driver.close();
    }
}
