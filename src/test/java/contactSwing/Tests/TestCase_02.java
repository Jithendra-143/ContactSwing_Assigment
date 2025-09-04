package contactSwing.Tests;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import contactSwingPages.RegisterPage;

public class TestCase_02 {

WebDriver driver;
	
	@BeforeClass
	public void setUp() {
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://app.contactswing.ai/");
		driver.manage().window().maximize();
	}
	
	@Test
	 public void testRegisterPage() throws Exception {
		
		RegisterPage register=new RegisterPage(driver);
		register.signUpLinke();
		register.SetUserName(randomestring()+"@gmail.com");
		register.SetPassword("Jittu@8923");
		register.setcheckBoxs();
		
		register.iFrame();
		
		register.createAccountBtn();
		Thread.sleep(1000);
		register.Verification();
		
	}
	
	public String randomestring() {
		String generatedstring=RandomStringUtils.randomAlphanumeric(5);
		return generatedstring;
	}
	@AfterClass
	public  void tearDown() {
//		driver.close();
		driver.quit();
	}
	

}
