package com.automation.shopperstack_framework.tests;



import org.testng.Assert;
import org.testng.annotations.Test;

import com.automation.shopperstack_framework.base.BaseClass;
import com.automation.shopperstack_framework.pages.HomePage;
import com.automation.shopperstack_framework.pages.LoginPage;
import com.automation.shopperstack_framework.pages.DashboardPage;
import com.automation.shopperstack_framework.utils.ConfigReader;

public class LoginTest extends BaseClass
{

	@Test
	public void adminLoginTest()
	{

        // Navigate to Login page
        HomePage hp = new HomePage(driver);
        hp.clickLogin();

        // Perform Admin login
        LoginPage lp = new LoginPage(driver);
        lp.clickAdminLogin();
        lp.login(ConfigReader.getProperty("adminEmail"), ConfigReader.getProperty("adminPassword"));

        //Verify Dashboard loaded
        DashboardPage dp = new DashboardPage(driver);

        boolean status = dp.isLogoutButtonVisible();

        Assert.assertTrue(status, "Login failed: Logout button not visible");
	    
	}
    
    
}