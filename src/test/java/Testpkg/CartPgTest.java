package Testpkg;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

import Basepkg.BaseClass;

public class CartPgTest extends BaseClass{

	@Test(priority = 1)
	public void textVerifiation()
	{
		
		wait.until(ExpectedConditions.urlContains("cart.html"));
		cartpg.textVerify("Your Cart");
	}
	
	@Test(priority = 2)
	public void checkoutClick() throws Exception
	{
		
		cartpg.checkout();
	
	}
}
