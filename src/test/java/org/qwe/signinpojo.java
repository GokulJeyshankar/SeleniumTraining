package org.qwe;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class signinpojo extends BaseClass {

	public signinpojo() {
		PageFactory.initElements(driver, this);

	}

	
	
	@FindBy(xpath = "//a[text()='Create new account']")
	private WebElement createNewAcc;

	@FindBy(xpath = "(//input[@type='text'])[1]")
	private WebElement firstnametextBox;

	@FindBy(xpath = "(//input[@type='text'])[2]")
	private WebElement secondnametextBox;

	@FindBy(xpath = "(//input[@type='text'])[5]")
	private WebElement mobileorEmailtextBox;

	@FindBy(name = "reg_passwd__")
	private WebElement newpassword;

	public WebElement getcreatenewacc() {
		return createNewAcc;
	}

	public WebElement getFirstnametextBox() {
		return firstnametextBox;
	}

	public WebElement getSecondnametextBox() {
		return secondnametextBox;
	}

	public WebElement getMobileorEmailtextBox() {
		return mobileorEmailtextBox;
	}

	public WebElement getNewpassword() {
		return newpassword;
	}

	public WebElement getsecondnametextBox() {
		// TODO Auto-generated method stub
		return null;
	}

	public void getloginbutn() {
		// TODO Auto-generated method stub
		
	}

	public WebElement getEmailtextBox() {
		// TODO Auto-generated method stub
		return null;
	}

	public WebElement getpassword() {
		// TODO Auto-generated method stub
		return null;
	}

	public WebElement getEmail() {
		// TODO Auto-generated method stub
		return null;
	}

	public WebElement getemail() {
		// TODO Auto-generated method stub
		return null;
	}

}
