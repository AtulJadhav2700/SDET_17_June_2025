package TestNG.Basics;

import org.testng.annotations.Test;

public class InVocationCountExample {

    @Test(invocationCount = 5)
    public static void test1(){
        System.out.println("Test Case....1");
    }

    @Test(invocationCount = 100, invocationTimeOut = 1)
    public void test7(){
        System.out.println("Test case 7....");
    }

   /* @Test(priority = 1, invocationCount = 4,invocationTimeOut = 1)
    public void test2(){
        System.out.println("Atul");
    }

    @Test
    public void test3(){
        System.out.println("Test A....");
    } */
}
