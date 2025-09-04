package contactSwingPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage {
	
	public RegisterPage(WebDriver driver){
		
		super(driver);
	}
	
		//Locator
		@FindBy(xpath="//a[@class='signup-link']") WebElement SignUpLink;
		
		@FindBy(xpath="//input[@id='email']") WebElement userName;
		
		@FindBy(xpath="//input[@id='password']") WebElement password;		
		
		@FindBy(xpath="//input[contains(@id,'terms-conditions')]") WebElement Checkbox_terms;
		
		@FindBy(xpath="//input[contains(@id,'product-updates')]") WebElement checkbox_productude;
		
		@FindBy(xpath="//iframe[@title='reCAPTCHA']") WebElement iframe;
		
		@FindBy(xpath="//span[@role='checkbox']") WebElement checkbox_Robat;
		
		@FindBy(xpath="//button[text()='Create Account']") WebElement createAccount;		
		
		@FindBy(xpath="//h1[contains(text(),'OTP Verification ')]") WebElement OTP_verification;
		
		//Action Methods	
		public void signUpLinke() {
			SignUpLink.click();
		}
		
		public void SetUserName(String user) {
			userName.sendKeys(user);
		}
		
		public void SetPassword(String pwd) {
			password.sendKeys(pwd);
		}
		
		public void setcheckBoxs() {
			System.out.println("CheckBox is Terms:"+ Checkbox_terms.isDisplayed());
			Checkbox_terms.click();
			checkbox_productude.click();
			
		}
		
		public void iFrame() throws Exception {
			driver.switchTo().frame(iframe);
			Thread.sleep(5000);
			checkbox_Robat.click();
			Thread.sleep(8000);
			driver.switchTo().defaultContent();
		}
		
		public void createAccountBtn() {
			createAccount.click();
			
		}
		
		public void Verification() {
			System.out.println("Otp verification :"+OTP_verification.isDisplayed());		}

}
