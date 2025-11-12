package Fileoperate;
	
	import org.openqa.selenium.By;
	import org.openqa.selenium.JavascriptExecutor;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.edge.EdgeDriver;

	public class scriptE {
		public static void main(String[] args) throws Exception {
			System.setProperty("webdriver.edge.driver", "C:\\Users\\nsara\\eclipse-workspace\\Excel\\target\\msedgedriver.exe");
			WebDriver driver = new EdgeDriver();
			driver.get("https://www.facebook.com/");
			driver.manage().window().maximize();
			Thread.sleep(2000);
	WebElement ref = driver.findElement(By.id("email"));
	WebElement down = driver.findElement(By.xpath("//a[text()='Careers']"));
	JavascriptExecutor js = (JavascriptExecutor)driver;
	js.executeScript("arguments[0].setAttribute('value','selenium')",ref);
	js.executeScript("arguments[0].setAttribute('style','background:pink;border:8px solid green')",ref);
	Object executeScript = js.executeScript("return arguments[0].getAttribute('value')",ref);
	System.out.println(executeScript);
	js.executeScript("arguments[0].scrollIntoView(true)", down);
	Thread.sleep(2000);
	js.executeScript("arguments[1].scrollIntoView(false)",down,ref);


		}
	}


