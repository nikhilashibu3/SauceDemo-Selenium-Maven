package Pagepkg;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;


public class MainPage {

	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"menu\"]/ul/li[2]/a")
	WebElement healthLink;
	
	@FindBy(xpath="//*[@id=\"input-sort\"]")
	WebElement dropdownSelect;
	
	@FindBy(xpath="//*[@id=\"content\"]/div[3]/div[1]/div/div/div[2]/div/button")
	WebElement addtocartBtn;
	
	@FindBy(id="showMesg")
	WebElement successMsg;
	
	@FindBy(xpath = "//button[@id='cart-btn-toggle']")
	WebElement cartIcon;
	
	@FindBy(xpath = "//*[@id=\"cart-dropdown\"]/div/div/div[2]/a")
	WebElement checkoutLink;
	
	@FindBy(css = "a[data-content-piece='checkout']")
	WebElement proceedToCheckout;
	
	@FindBy(xpath = "//a[@data-content-piece='cart']")
	WebElement myCartCheckoutpg;
	
	@FindBy(css = "a.cart-delete-prod")
	WebElement deleteProductButton;
	
	@FindBy(xpath = "//h6[text()='Your cart is empty!']")
	WebElement emptyCartMessage;
	
	public MainPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//action methods
	
	private WebDriverWait getWait() {
        return new WebDriverWait(driver, Duration.ofSeconds(10));
    }
	
	public void productSort() throws Exception
	{
		healthLink.click();
	    getWait().until(ExpectedConditions.visibilityOf(dropdownSelect));
	    
	    Select productListing = new Select(dropdownSelect);
	    productListing.selectByVisibleText("Price (Low > High)");
			
	}
	public int productCount()
	{
		Select product =new Select(dropdownSelect);
		java.util.List<WebElement>options=product.getOptions();
		return options.size();	
	}
	
	public void cartIconClick() throws Exception
	{
		
		Actions actions = new Actions(driver);
		//used actions since the successmsg is hiding the carticon and fails to click
		actions.moveToElement(addtocartBtn).perform(); 
	    getWait().until(ExpectedConditions.elementToBeClickable(addtocartBtn));
	    addtocartBtn.click();
	    
	    cartIcon.click();
		getWait().until(ExpectedConditions.elementToBeClickable(checkoutLink));
		checkoutLink.click();
		Thread.sleep(2000);
	}
	
	public void proccedCheckout() throws Exception
	{
		
		getWait().until(ExpectedConditions.urlContains("/cart"));
		getWait().until(ExpectedConditions.visibilityOf(proceedToCheckout));
		proceedToCheckout.click();
	}
	
	public void cartItemsDelete()
	{
		myCartCheckoutpg.click();
		getWait().until(ExpectedConditions.urlContains("/cart"));
		deleteProductButton.click();
	}
	public boolean isEmptyCartMessageVisible()
	{
		try {
	        getWait().until(ExpectedConditions.visibilityOf(emptyCartMessage));
	        return true;
	    } 
		catch (Exception e) {
	        return false;
	    }
	}
}
