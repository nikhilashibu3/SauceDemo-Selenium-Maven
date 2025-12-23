package Pagepkg;


import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {

	WebDriver driver;
	public static WebDriverWait wait;
	
	
	@FindBy(xpath="//span[contains(text(),'Checkout: Your Information')]")
	WebElement checkoutText;
	
	@FindBy(id="first-name")
	WebElement fnField;
	
	@FindBy(id="last-name")
	WebElement lnField;
	
	@FindBy(id="postal-code")
	WebElement postalField;
	
	@FindBy(id="continue")
	WebElement continueBtn;
	
	@FindBy(id="finish")
	WebElement finishBtn;
	
	@FindBy(id="back-to-products")
	WebElement backHomeBtn;
	
	@FindBy(id="react-burger-menu-btn")
	WebElement menuBtn;
	
	@FindBy(id="logout_sidebar_link")
	WebElement logoutOptn;
	
	public CheckoutPage(WebDriver driver) {
		this.driver=driver;
		CheckoutPage.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}
	
	//action methods
	
	public boolean textVerify(String expct)
	{
		String actual=checkoutText.getText();
		return actual.equals(expct);
	}
	
	public void setValues(String fn, String ln, String pin)
	{
		fnField.sendKeys(fn);
		lnField.sendKeys(ln);
		postalField.sendKeys(pin);
		continueBtn.click();
	}
	
	public void finishClick() throws Exception
	{
		try
		{
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView(false);", finishBtn);
			Thread.sleep(2000);
			finishBtn.click();
			System.out.println("Successfully scrolled to and clicked the element.");
		} 
		catch (Exception e) {
			System.err.println("An error occurred during the test: " + e.getMessage());
		}
		

	}
	
	public void backHome()
	{	
		
		backHomeBtn.click();
	}
	public void logout()
	{
		menuBtn.click();
		
		WebElement logoutLink = wait.until(ExpectedConditions.elementToBeClickable(logoutOptn));
	    logoutLink.click();
	    wait.until(ExpectedConditions.urlContains("https://www.saucedemo.com/"));
		
	}
}
