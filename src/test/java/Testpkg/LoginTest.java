package Testpkg;

import org.testng.annotations.Test;

import Basepkg.BaseClass;

public class LoginTest extends BaseClass{

	@Test
	public void logintest() throws Exception
	{
		loginpg.loginpageTest();
	}
	
}
