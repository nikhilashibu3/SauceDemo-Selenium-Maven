package Testpkg;

import org.testng.annotations.Test;

import Basepkg.Baseclass;

public class LoginTest extends Baseclass{

	@Test
	public void login() throws Exception
	{
		loginpg.loginClick();
		Thread.sleep(2000);
		loginpg.setValues("nikhilashibu3@gmail.com","Nikhi@123" );
		Thread.sleep(2000);
		
	}
}
