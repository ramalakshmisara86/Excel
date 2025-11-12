package Fileoperate;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Task {
		public static void main(String[] args) throws Exception {
		String setProperty = System.setProperty("webdriver.edge.driver", "C:\\Users\\nsara\\eclipse-workspace\\Excel\\target\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		driver.get("https://demo.guru99.com/test/guru99home/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		//WebElement frames = driver.findElement(By.xpath("//iFrame[@id='a077aa5e']"));
		//driver.switchTo().frame(frames);
		//driver.findElement(By.xpath("//img[@src='jmeter720.png']")).click();
		
		List<WebElement> frames1=driver.findElements(By.tagName("iFrame"));
		System.out.println(frames1.size());
		for (int i1=0;i1<frames1.size();i1++) {
		try {
		driver.switchTo().frame(i1);
		driver.findElement(By.xpath("//img[@src='Jmeter720.png']")).click();
		}
		catch(Exception e) {
		System.out.println("Image is not available "+ i1);
		driver.switchTo().parentFrame();
					}
						
					
				}
				
				
				
				
			}
		}


