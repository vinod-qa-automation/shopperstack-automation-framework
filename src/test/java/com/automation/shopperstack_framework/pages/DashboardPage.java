package com.automation.shopperstack_framework.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DashboardPage
{
  WebDriver driver;
  WebDriverWait wait;
  
  @FindBy(css = "svg[data-testid='SettingsIcon']")
  WebElement settingsBtn;
  
  @FindBy(xpath = "//li[text()='Logout']")
  WebElement logoutBtn;
  
 public DashboardPage(WebDriver driver)
 {
	 this.driver=driver;
	 PageFactory.initElements(driver, this);
	 wait=new WebDriverWait(driver,Duration.ofSeconds(10));
 }
 
 public boolean isLogoutButtonVisible() {

	    wait.until(ExpectedConditions.visibilityOf(settingsBtn));

	    wait.until(ExpectedConditions.elementToBeClickable(settingsBtn));

	    settingsBtn.click();

	    wait.until(ExpectedConditions.visibilityOf(logoutBtn));

	    return logoutBtn.isDisplayed();
	}
}
 

