package com.crm.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	@FindBy(className = "ico-login")
	public WebElement login_link ;
	
	@FindBy(id = "Email")
	public WebElement email ;
	
	@FindBy(id = "Password")
	public WebElement password ;
	
	@FindBy(css = ".button-1.login-button")
	public WebElement login_button ;
	
	@FindBy(xpath  = "//a[contains(text(),'Books')]")
	public WebElement books ;
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement getLoginLink() {
		return login_link;
	}
	
	public WebElement getEmail() {
		return email;
	}
	
	public WebElement getPassword() {
		return password;
	}
	
	public WebElement getLoginbutton() {
		return login_button;
	}
	
	public WebElement getBooks() {
		return books;
	}
}