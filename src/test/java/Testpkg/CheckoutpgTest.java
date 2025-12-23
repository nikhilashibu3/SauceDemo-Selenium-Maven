package Testpkg;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

import Basepkg.BaseClass;

public class CheckoutpgTest extends BaseClass{

	@Test(priority = 1)
	public void textVerfication()
	{
		
		checkoutpg.textVerify("Checkout: Your Information");
	}
	
	@Test(priority = 2)
	public void fillDetails()
	{
		
		checkoutpg.setValues("Nikhila", "Shibu", "695302");
		
	}
	
	@Test(priority = 3)
	public void VerifyandFinish() throws Exception
	{
		
		checkoutpg.finishClick();
		wait.until(ExpectedConditions.urlContains("/checkout-complete.html"));
		checkoutpg.backHome();
	}
	
	@Test(priority = 4)
	public void logout()
	{	
		
		wait.until(ExpectedConditions.urlContains("inventory"));
		checkoutpg.logout();
	}
}
