package TestNG.Basics;

import org.testng.annotations.*;

public class AnotationOfTestNG {

    @Test
    public void test1(){
        System.out.println("Test");
    }

    @BeforeMethod
    public void beforeMethod(){
        System.out.println("Before Method");
    }

    @AfterMethod
    public void afterMethod(){
        System.out.println("After Method");
    }

    @BeforeSuite
    public void beforeSuite(){
        System.out.println("Before suite");
    }

    @AfterSuite
    public void afterSuite(){
        System.out.println("After suite");
    }

    @AfterClass
    public void afterClass(){
        System.out.println("After class");
    }

    @BeforeClass
    public void beforeClass(){
        System.out.println("Before Class");
    }

    @AfterTest
    public void afterTest(){
        System.out.println("After Test");
    }

    @BeforeTest
    public void beforeTest(){
        System.out.println("Before Test");
    }
}
