package contactSwing.Tests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import contactSwingPages.LoginPage;

public class TestCase_01 {
	
WebDriver driver;
	
	@BeforeClass
	public void setUp() {
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://app.contactswing.ai/");
		driver.manage().window().maximize();
	}
	
	@Test
	 public void testLogin() throws Exception {
		
		LoginPage lp=new LoginPage(driver);
		lp.SetUserName("jithendralakshmisetty143@gmail.com");
		lp.SetPassword("Jittu@89");
		lp.iFrame();
		
		lp.setLogin();
		Thread.sleep(1000);
		Assert.assertEquals(driver.getTitle(), "ContactSwing");
		
	}
	
	@AfterClass
	public  void tearDown() {
//		driver.close();
		driver.quit();
	}
	

}
