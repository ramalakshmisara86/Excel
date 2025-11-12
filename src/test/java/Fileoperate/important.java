package Fileoperate;

import java.util.*;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class important {
	public static void main(String[] args) throws Exception {
		String setProperty = System.setProperty("webdriver.edge.driver", "C:\\Users\\nsara\\eclipse-workspace\\Excel\\target\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("samsung",Keys.ENTER);
		driver.findElement(By.xpath("(//div[@class='KzDlHZ'])[1]")).click();
		driver.findElement(By.xpath("(//div[@class='KzDlHZ'])[2]")).click();
		driver.findElement(By.xpath("(//div[@class='KzDlHZ'])[3]")).click();
		driver.findElement(By.xpath("(//div[@class='KzDlHZ'])[4]")).click();
		String parent = driver.getWindowHandle();
		System.out.println(parent);
		Set<String> allurl = driver.getWindowHandles();
		System.out.println(allurl);
//		for(String x:allurl) {
//			if(!parent.equals(x)) {
//				driver.switchTo().window(x); 
//			}}
List<String>a=new ArrayList<String>(allurl);
driver.switchTo().window(a.get(3));
}}