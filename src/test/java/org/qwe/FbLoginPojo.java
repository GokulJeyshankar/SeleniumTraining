package org.qwe;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FbLoginPojo extends BaseClass {

	// 1.non parameterized constructor
	public FbLoginPojo() {
		PageFactory.initElements(driver, this);

	}

	// 2.private webelements
	// webelement email = driver.findelement(By.id("Email"));
	@FindAll({

			@FindBy(xpath = "//input[@id='email']"), @FindBy(xpath = "//input[@name='email']"),
			@FindBy(xpath = "//input[@aria-label='Email address or phone number']")

	})

	private WebElement email;

	@FindBy(xpath = "//input[@aria-label='Password']")
	private WebElement password;

	@FindBy(name = "login")
	private WebElement loginbutn;

	public WebElement getotp;

	public WebElement getLoginpage;
 

	// Getters to access webelement outside the class

	public WebElement email() {
		return email;
	}

	public WebElement getPassword() {
		return password;
	}

public WebElement getLoginbutn() {
	return loginbutn;
	

        		   
        	   }

public WebElement getemail() {
	// TODO Auto-generated method stub
	return null;
}

public WebElement getEmail() {
	// TODO Auto-generated method stub
	return null;
}

public WebElement getLoginpage() {
	// TODO Auto-generated method stub
	return null;
}
		
	}





   




  

