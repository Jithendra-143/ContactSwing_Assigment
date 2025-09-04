package contactSwingPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
	
	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	
	//Locator
	@FindBy(xpath="//input[@id='email']") WebElement userName;
	
	@FindBy(xpath="//input[@id='password']") WebElement password;
	
	@FindBy(xpath="//iframe[@title='reCAPTCHA']") WebElement iframe;
	
	@FindBy(xpath="//span[@role='checkbox']") WebElement checkboxRobat;
	
	@FindBy(xpath="//button[text()='Sign in']") WebElement signbtn;
	
	
	//Action Methods	
	public void SetUserName(String user) {
		userName.sendKeys(user);
	}
	
	public void SetPassword(String pwd) {
		password.sendKeys(pwd);
	}
	
	public void iFrame() throws Exception {
		driver.switchTo().frame(iframe);
		Thread.sleep(5000);
		checkboxRobat.click();
		Thread.sleep(8000);
		driver.switchTo().defaultContent();
	}


	public void setLogin() {
		signbtn.click();

	}


}
