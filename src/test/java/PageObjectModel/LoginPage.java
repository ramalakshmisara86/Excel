package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	WebDriver driver;
	//constructor
	LoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	//Locators
	By username_loc=By.xpath("//input[@placeholder='Username']");	
	By password_loc=By.xpath("//input[@placeholder='Password']");
	By login_loc=By.xpath("//button[normalize-space()='Login']");

	//Actions
	public void setusername(String user) {
		driver.findElement(username_loc).sendKeys(user);
		
	}
	public void setpassword(String pwd) {
		driver.findElement(password_loc).sendKeys(pwd);
	
}
	public void setlogin(String login) {
		driver.findElement(login_loc).sendKeys(login);
}}	

  