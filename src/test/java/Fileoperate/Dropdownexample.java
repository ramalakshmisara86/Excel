package Fileoperate;

import java.util.Collection;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdownexample {
	
	
	
	public static <webelement> void main (String[]args) throws InterruptedException {
		System.setProperty("Webdriver.edge.driver", "C:\\Users\\nsara\\eclipse-workspace\\Excel\\target\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		String S = "https://www.globalsqa.com/demo-site/select-dropdown-menu/";
		driver.navigate().to(S);
		
		WebElement dropdown = driver.findElement(By.tagName("select"));
	Select S1 = new Select(dropdown);
//		S1.selectByIndex(30);
//		Thread.sleep(2000);
//		S1.selectByValue("ARG");
//		Thread.sleep(2000);
//		S1.selectByVisibleText("India");
    boolean multiple = S1.isMultiple();
    System.out.println(multiple);
	
	List<WebElement> options = S1.getOptions();
    	for(int i=0;i<options.size();i++) {
		String text = options.get(i).getText();
		System.out.println(text);
	}







	
	}

}