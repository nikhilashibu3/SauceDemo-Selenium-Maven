package Pagepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

	WebDriver driver;
	public static WebDriverWait wait;
	
	@FindBy(xpath="//span[contains(text(),'My Account')]")
	WebElement myaccount;
	
	@FindBy(xpath="//*[@id=\"cont-login-with-email\"]/form/div[1]/input")
	WebElement emailField;
	
	@FindBy(xpath="//*[@id=\"cont-login-with-email\"]/form/div[2]/input")
	WebElement passwordField;
	
	@FindBy(xpath="//button[contains(text(),'Log in')]")
	WebElement loginBtn;
	
	@FindBy(xpath="//*[@id=\"top-links\"]/ul/li[1]/ul/li[5]/a")
	WebElement loginLink;
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		LoginPage.wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		PageFactory.initElements(driver, this);
	}
	
	//action methods
	public void loginClick() throws Exception
	{
		myaccount.click();
		wait.until(ExpectedConditions.elementToBeClickable(loginLink));
		loginLink.click();
	}
	
	public void setValues(String email, String password)
	{
		emailField.sendKeys(email);
		passwordField.sendKeys(password);
		loginBtn.click();
		
	}
	
}
