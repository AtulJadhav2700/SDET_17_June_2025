package TestNG.Basics;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependsOnMethod {

    @Test
    public void verifyLogin(){
        Assert.assertTrue(false);
        System.out.println("Verify login...");
    }

    @Test(dependsOnMethods = {"verifyLogin"})
    public void verifyLoginWithHomePage(){
        System.out.println("Verify login with Homepage...");
    }

    @Test
    public void verifyAccountCreation(){
        System.out.println("Verify account Creation...");
    }
}
