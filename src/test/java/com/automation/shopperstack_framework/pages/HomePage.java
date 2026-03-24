package com.automation.shopperstack_framework.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    // Declaration
    @FindBy(xpath = "//button[text()='Login']")
    WebElement loginBtn;

    // Initialization
    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
       wait =new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Action
    public void clickLogin() {

        

    	wait.until(ExpectedConditions.visibilityOf(loginBtn));
    	wait.until(ExpectedConditions.elementToBeClickable(loginBtn));

        loginBtn.click();
    }
}
