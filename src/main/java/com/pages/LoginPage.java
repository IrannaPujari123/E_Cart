package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	@FindBy(xpath="//*[@id=\"login-username\"]") WebElement txtEmail;
	@FindBy(xpath="//*[@id=\"login-password\"]") WebElement txtPassword;
	@FindBy(xpath="//*[@id=\"login-remember\"]") WebElement checkReminder;
	@FindBy(xpath="//*[@id=\"login_form\"]/div[5]/div/button") WebElement btnlogin;
	
	public LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public void email(String Email)
	{
		txtEmail.sendKeys(Email);
	}
	public void password(String Password)
	{
		txtPassword.sendKeys(Password);
	}
	public void reminder()
	{
		checkReminder.click();
	}
	public void logIn()
	{
		btnlogin.click();
	}
	// driver.findElement(By.id("value")).sendKeys();
	// driver.findElement(By.id("value")).click();

}
