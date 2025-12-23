package Testpkg;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import Basepkg.Baseclass;

public class MainTest extends Baseclass{
	
	@Test(priority = 1)
	public void productsortTest() throws Exception
	{
		
		mainpg.productSort();
	}
	
	@Test (priority = 2)
	public void dropdownElementsCount()
	{
		int dropdownelementCount=mainpg.productCount();
		System.out.println("Total count of elements in dropdown are "+dropdownelementCount);
	}
	
	@Test (priority = 3)
	public void addToCartTest() throws Exception
	{
		mainpg.cartIconClick();
		
	}
	
	@Test (priority = 4)
	public void proccedCheckoutTest() throws Exception
	{
		mainpg.proccedCheckout();
	}
	
	@Test(priority = 5)
	public void deleteCartItems()
	{
		mainpg.cartItemsDelete();
		boolean isMessageVisible = mainpg.isEmptyCartMessageVisible();
	    assertTrue(isMessageVisible, "Your cart is not empty");
	}
}
