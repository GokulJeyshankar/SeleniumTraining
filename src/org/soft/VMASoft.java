package org.soft;

import java.time.Duration;
import java.util.Scanner;

import javax.tools.JavaFileManager.Location;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class VMASoft {

	public static <webdriver> void main(String[] args) throws InterruptedException {
	
		
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\shanmugapriyas\\eclipse-workspace\\Softvma\\driver\\chromedriver.exe");

		WebDriver driver = new ChromeDriver();

		driver.get(" https://billdesk2.yenerp.com/");

		driver.manage().window().maximize();

		String pageTitle = driver.getTitle();
		System.out.println("current page Title : " + pageTitle);

		String pageUrl = driver.getCurrentUrl();
		System.out.println("current page url : " + pageUrl);

		WebElement email = driver.findElement(By.xpath("(//input['type=email'])[1]"));
		email.sendKeys("2222");

		WebElement pass = driver.findElement(By.xpath("	(//input['@login-input'])[2]"));
		pass.sendKeys("Expense@123");

		WebElement loginbtn = driver.findElement(By.xpath("(//button['login-btn:before'])[8]"));
		loginbtn.click();

		Thread.sleep(2000);

		WebDriverWait waitn = new WebDriverWait(driver, Duration.ofSeconds(15));

		WebElement newex = waitn.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//button[contains(@class,'btn-primary') and contains(normalize-space(.),'New Expense')]")));

		newex.click();

		Thread.sleep(2000);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		WebElement srch = driver.findElement(By.xpath("(//input['value= Madurai Meenashi Temple'])[14]"));
		srch.click();
		srch.sendKeys("Madurai Meenashi Temple");
		srch.click();

		WebElement srchexp = driver.findElement(By.xpath("(//input['@value=Transport'])[15]"));
		srchexp.click();
		srchexp.sendKeys("Transport");
		srchexp.click();

		WebElement cat = driver.findElement((By.xpath("(//input['value=\"Toll Charges\"'])[16]")));

//		cat.sendKeys("Toll Charges");
//		
//		cat.submit();
		Thread.sleep(2000);
		WebElement searchemp = driver.findElement(By.xpath("(//input['value=\"Gowtham S\"\"'])[18]"));

		WebElement Amt = driver.findElement(By.xpath("(//input['value=\"100\"'])[19]"));
				
		
		WebElement sumt = driver.findElement(By.xpath("(//button['type=\"Submit Expense\"'])[29]"));

		Thread.sleep(2000);
		WebElement user = driver.findElement(By.xpath("//button[@aria-label='User menu']"));
		user.click();

		WebElement lguot = driver.findElement(By.xpath("(//button['class=\"Sign Out\"'])[26]"));
		lguot.click();

		WebElement signout = driver.findElement(By.xpath("(//button['type=\"button\"'])[25]"));
		signout.click();

		System.out.println(" Employe Name : Gowtham S ");

		System.out.println(" Location  : Madurai Meenashi Temple ");

		System.out.println(" Category : Transport  ");

		System.out.println(" Amount : 100 ");

		System.out.println("Given By : Mohamed Shrief S ");

	}

}
