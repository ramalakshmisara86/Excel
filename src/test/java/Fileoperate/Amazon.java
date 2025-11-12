	package Fileoperate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.edge.EdgeDriver;
 
public class Amazon {
	public static void main (String args[]) throws Exception {
		System.setProperty("Webdriver.edge.driver", "C:\\Users\\nsara\\eclipse-workspace\\Excel\\target\\msedgedriver.exe");
		
		WebDriver driver = new EdgeDriver();
		String url = "https://www.facebook.com/";
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		WebElement user= driver.findElement(By.xpath("//input[@id='email']"));
		user.sendKeys("rudhrasara@gmail.com");
		Thread.sleep(2000);
		WebElement pass = driver.findElement(By.name("pass"));	
		pass.sendKeys("abcd*123");
		Thread.sleep(2000);
		WebElement loginButton = driver.findElement(By.partialLinkText("For"));	
		loginButton.click();		
			


	}
	
		
	}


