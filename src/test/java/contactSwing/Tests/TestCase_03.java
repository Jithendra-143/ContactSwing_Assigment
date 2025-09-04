package contactSwing.Tests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import contactSwingPages.LoginPage;

public class TestCase_03 {
	WebDriver driver;
	LoginPage login;
	
	@BeforeClass
	public void setUp() {
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://app.contactswing.ai/");
		driver.manage().window().maximize();
	}
	
	@Test
	 public void testAIAgent() throws Exception {
		login=new LoginPage(driver);
		
		
	}

}
