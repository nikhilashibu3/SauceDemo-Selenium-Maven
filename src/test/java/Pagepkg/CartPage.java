package Pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {

	WebDriver driver;
	
	@FindBy(xpath="//span[contains(text(),'Your Cart')]")
	WebElement cartText;
	
	@FindBy(id="checkout")
	WebElement checkoutBtn;
	
	public CartPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//action methods
	public boolean textVerify(String expctText)
	{
		String actual= cartText.getText();
		return actual.equals(expctText);
	}
	
	public void checkout() throws Exception
	{
		checkoutBtn.click();
		
	}
}
