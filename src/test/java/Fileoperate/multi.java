package Fileoperate;

import java.util.Collection;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class multi {
	
		
		
		public static <webelement> void main (String[]args) {
			System.setProperty("Webdriver.edge.driver", "C:\\Users\\nsara\\eclipse-workspace\\Excel\\target\\msedgedriver.exe");
			WebDriver driver = new EdgeDriver();
			driver.get("https://www.globalsqa.com/demo-site/select-dropdown-menu");

										
			WebElement dropdown = driver.findElement(By.tagName("select"));
			Select S1 = new Select(dropdown);
	    //boolean multiple = S1.isMultiple();
	    //System.out.println(multiple);
		
		List<WebElement> options = S1.getOptions();
		for(int i = options.size() - 1; i >= 0; i--) {
		    String text = options.get(i).getText();
		    System.out.println(text);
					
		   	
//			S1.selectByIndex(0);
//			S1.selectByIndex(1);
//			S1.selectByIndex(2);
//			S1.selectByIndex(3);
					
		}

		}
		}
