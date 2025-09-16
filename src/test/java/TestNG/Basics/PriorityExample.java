package TestNG.Basics;

import org.testng.Assert;
import org.testng.annotations.Test;

public class PriorityExample {

    @Test(priority = 1)
    public static void Test6(){
        System.out.println("Test case 6");
    }

    @Test(priority = 3)
    public static void Test2(){
        Assert.assertTrue(false);
        System.out.println("Test case 2");
    }

    @Test(priority = 2)
    public  void Test3(){
        System.out.println("Test case 3");
    }

    @Test
    public  void Test1(){
        System.out.println("Test case 1");
    }

    @Test(priority = -2)
    public  void Test5(){
        System.out.println("Atul Jadhav");
    }
}
