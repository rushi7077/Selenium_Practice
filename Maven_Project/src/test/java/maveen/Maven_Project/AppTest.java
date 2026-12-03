package maveen.Maven_Project;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AppTest

{
	@Test
	public void open() throws InterruptedException {
		
		WebDriver driver;
		   
		   driver = new ChromeDriver();

		    driver.manage().window().maximize();
		    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		    driver.get("https://www.saucedemo.com/");
		    
		    Thread.sleep(1000);
		    
		    driver.close();
		
	}

}
