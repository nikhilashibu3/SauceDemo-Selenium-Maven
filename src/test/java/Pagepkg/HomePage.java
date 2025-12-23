package Pagepkg;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class HomePage {
	
	WebDriver driver;
	
	@FindBy(xpath="//button[contains(text(),'Add to cart')]")
	List<WebElement> addToCartBtn;
	
	@FindBy(xpath="//div[contains(text(),'Swag Labs')]")
	WebElement textHomepg;
	
	@FindBy(xpath="//select[@class='product_sort_container']")
	WebElement dropdownSelect;
	
	@FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a")
	WebElement cartIcon;
	
	
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//action methods
	
	public String titleVerify()
	{
		return driver.getTitle();
	}
	
	public boolean textVerify(String expctTitle)
	{
		String actualTitle=textHomepg.getText();
		return actualTitle.equals(expctTitle);
	}
	
	public void dropdownSelect()
	{
		Select productListing =new Select(dropdownSelect);
		productListing.selectByVisibleText("Price (low to hig)");
	}
	
	public void addToCart()
	{
		for(WebElement cartbtn: addToCartBtn) {
			cartbtn.click();
		}
	}
	
	public void cartPage()
	{
		cartIcon.click();
	}
}
