package contactSwingPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class AI_AgentsCreation extends BasePage {
	Actions action=new Actions(driver);
	
	public AI_AgentsCreation(WebDriver driver) {
		super(driver);
		
}	
	
			//Locator
			@FindBy(xpath="//span[text()='AI Agents']") WebElement AI_Agent;
	
			@FindBy(xpath="//button[@id='create-assistant-button']") WebElement New_AI_Agent;
			
			@FindBy(xpath="//span[text()='Create From Scratch']") WebElement CreateScratch;
			
			@FindBy(xpath="//h4[text()='Creating New AI Agent']") WebElement CreateAgentText;				
			
			@FindBy(xpath="//span[starts-with(text(),'Chat AI')]") WebElement ChatAIAgent;
			
			@FindBy(xpath="//button[text()='Next']") WebElement NextBtn;
			
			@FindBy(xpath="//input[@name='name']") WebElement NameText;			
			
			@FindBy(xpath="//a[text()='Create Action']") WebElement DisplayCreateAction;
			
			@FindBy(xpath="//div[text()='Select a Prompt']") WebElement Template;
			
			public void clickAgent() {
				AI_Agent.click();
			}
			
			public void clickNewAgent() {
				New_AI_Agent.click();
//				Actions action=new Actions(driver);
				action.click(CreateScratch).build().perform();
			}
			
			public void verifyCreatingAIAgent() {
				System.out.println("Create Ai_Agent display :"+CreateAgentText.isDisplayed());
			}
			
			public void SelectChatAi() {
				action.click(ChatAIAgent).build().perform();
				NextBtn.click();
			}
			
			public void Configration(String name) {
				NameText.sendKeys(name);
				NextBtn.click();
				
			}
			
			public void verifyCreatAction() {
				System.out.println("Create action display :"+DisplayCreateAction.isDisplayed());
				NextBtn.click();
			}
}
