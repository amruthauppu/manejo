package testCases;

import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.Test;


import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC001_LoginTest extends BaseClass{

	@Test(groups={"Sanity"})
	public void verify_login()
	{
		logger.info("****** Startign TC_001_LoginTest *****");
		
		try
		{
	
		//Login
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
		Thread.sleep(3000);
		lp.clickLogin();
		
		//MyAccount
		MyAccountPage macc=new MyAccountPage(driver);
		boolean targetPage=macc.isMyAccountPageExists();
		
		Assert.assertTrue(targetPage);
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		logger.info("****** Finished TC_001_LoginTest *****");
	}
	
}
