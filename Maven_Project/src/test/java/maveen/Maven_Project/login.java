package maveen.Maven_Project;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


public class login {
	@Test
	public void open() throws InterruptedException {
		
		WebDriver driver;
		   
		   driver = new ChromeDriver();

		    driver.manage().window().maximize();
		    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		    
		    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			driver.findElement(By.xpath("//input[starts-with(@name,'username')]")).sendKeys("Admin");
			driver.findElement(By.xpath("//input[starts-with(@name,'password')]")).sendKeys("admin123");
			driver.findElement(By.xpath("//button[starts-with(@class,'oxd-button')]")).click();
			
			
	}
}
