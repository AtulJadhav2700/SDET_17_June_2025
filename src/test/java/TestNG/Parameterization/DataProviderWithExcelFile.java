package TestNG.Parameterization;

import org.testng.annotations.Test;

/*public class DataProviderWithExcel {
    @DataProvider(name = "test-data")
    public Object[][] dataProviderFun() throws IOException {
        Object[][] arrayObject = getExcelData("Desktop/Book1.xlsx", "TestCases");
        return arrayObject;
    }
}

public Object[][] getExcelData(String filepath, String sheetName) throws IOException {
    FileInputStream Fis=new FileInputStream(filepath);
    Workbook Wb=new XSSFWorkbook(Fis);
    Sheet sh=Wb.getSheet(sheetName);

    int row=sh.getPhysicalNumberOfRows();
    int cols=sh.getRow('0').getLastCellNum();

    Object[][] data=new Object[row-1][cols];
    for(int i=1; i<row; i++){
        Row r=sh.getRow(i);
        for(int j=0; j<cols; j++){
            Cell c= r.getCell(j);
            data[i-1][j]=c.tostring();

        }
    }
    return  data;
}

@Test(dataProvider = "test-data")
public void verifySouceDemowithValidData(String username, String Password) throws InterruptedException {

    WebDriver driver=new ChromeDriver();
    driver.navigate().to("https://www.saucedemo.com/");

    WebElement usernametextbox = driver.findElement(By.id("user-name"));
    WebElement Passwordtextbox = driver.findElement(By.id("password"));
    WebElement loginbutton = driver.findElement(By.id("login-button"));

    usernametextbox.sendKeys(username);
    Thread.sleep(2000);
    Passwordtextbox.sendKeys(Password);
    Thread.sleep(2000);
    loginbutton.click();
    Thread.sleep(2000);
    driver.close();
}
*/