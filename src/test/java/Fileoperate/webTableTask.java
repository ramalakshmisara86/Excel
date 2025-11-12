package Fileoperate;


	import java.util.List;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.edge.EdgeDriver;

	public class webTableTask {
		public static void main(String[] args) {
		System.setProperty("webdriver.edge.driver", "C:\\Users\\nsara\\eclipse-workspace\\Excel\\target\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		driver.get("https://demo.guru99.com/test/web-table-element.php");
		driver.manage().window().maximize();
		WebElement table = driver.findElement(By.tagName("table"));
		WebElement tbody = table.findElement(By.tagName("tbody"));
		List<WebElement> trows = tbody.findElements(By.tagName("tr"));

		boolean companyFound = false;

	    for (WebElement trow : trows) {
	        List<WebElement> tdatas = trow.findElements(By.tagName("td"));
	        if (tdatas.size() > 0) {
	            String cmpn = tdatas.get(0).getText();
	            if (cmpn.contains("IDFC L")) {
	                String text = tdatas.get(3).getText(); 
	                System.out.println("Company: " + cmpn);
	                System.out.println("Current Price: " + text);
	                companyFound = true;
	            }
	        }
	    }

	    if (!companyFound) {
	        System.out.println("IDFC L company is not available");
	}
		}
		}

