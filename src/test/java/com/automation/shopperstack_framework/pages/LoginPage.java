package com.automation.shopperstack_framework.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    //  Declaration
    
    
   @FindBy(xpath = "//button[text()='Admin Login']")
   WebElement adminLoginBtn;
    
    @FindBy(name = "Email")
    WebElement email;

    @FindBy(id = "Password")
    WebElement password;

    @FindBy(xpath = "//span[.='Login']")
    WebElement loginBtn;

    // Initialization
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    
    
    public void clickAdminLogin()
    {
        wait.until(ExpectedConditions.visibilityOf(adminLoginBtn));
        wait.until(ExpectedConditions.elementToBeClickable(adminLoginBtn));
        adminLoginBtn.click();
    }
    
    public void enterEmail(String user) {
    	  wait.until(ExpectedConditions.visibilityOf(email));
        email.sendKeys(user);
    }

    public void enterPassword(String pass) {
    	  wait.until(ExpectedConditions.visibilityOf(password));
        password.sendKeys(pass);
    }

    public void clickLogin() {
    	wait.until(ExpectedConditions.elementToBeClickable(loginBtn));
        loginBtn.click();
    }
    
    // Utilization
    public void login(String user, String pass) {
    	
    	enterEmail(user);
    	enterPassword(pass);
    	clickLogin();
    }
}
