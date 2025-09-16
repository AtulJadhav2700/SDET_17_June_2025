package TestNG.Basics;

import org.testng.annotations.Test;

public class DisableTestCase {

    @Test
    public void t1(){
        System.out.println("Test 11...");
    }

    @Test(enabled = false)
    public void t2(){
        System.out.println("Test 22...");
    }

    @Test
    public void t3(){
        System.out.println("Test 33...");
    }

    @Test
    public void t4(){
        System.out.println("Test 44...");
    }
}
