package TestNG.Basics;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependsOnGroup {

    @Test(groups = "Smoke")
    public static void test1(){
        Assert.assertTrue(false);
        System.out.println("Test Case 1...");
    }

    @Test(dependsOnGroups = {"Smoke"})
    public static void test2(){
        System.out.println("Test Case 2...");
    }

    @Test
    public static void test3(){
        System.out.println("Test Case 3...");
    }
}
