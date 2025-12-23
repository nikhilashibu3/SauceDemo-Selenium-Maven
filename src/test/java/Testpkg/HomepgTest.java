package Testpkg;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import Basepkg.BaseClass;

public class HomepgTest extends BaseClass{

	@Test(priority = 1)
	public void titleVerification()
	{
		
		wait.until(ExpectedConditions.urlContains("inventory.html"));
		String actual=homepg.titleVerify();
		Assert.assertEquals(actual, "Swag Labs");
	}
	
	@Test(priority = 2)
	public void textVerification()
	{
		
		homepg.textVerify("Swag Labs");
	}
	
	@Test(priority = 3)
	public void productSort()
	{
		
		homepg.dropdownSelect();
	}
	
	@Test(priority = 4)
	public void addProductsToCart() throws Exception
	{
		
		homepg.addToCart();
	}
	
	@Test(priority = 5)
	public void cartIconClick()
	{
		test=extent.createTest("CartIcon Click");
		homepg.cartPage();
	}
}	

