package com.TestCase;



import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.Base.BaseClass;

public class LoginTestCase extends BaseClass {
	
	@Test(dataProvider = "td")
	void testvalidInput(String email,String password,String isValid)
	{
		lp.email(email);
		lp.password(password);
		lp.reminder();
		lp.logIn();
		if(isValid.equalsIgnoreCase("true"))
		{
			Assert.assertEquals(driver.getCurrentUrl(), "https://javabykiran.in/other/CC/index.php?_a=account////////");
		}else if(isValid.equalsIgnoreCase("false"))
		{
			Assert.assertEquals(driver.getTitle(), "Login");
		}
	}
	@DataProvider(name="td")
	 String [][]testdata()
	{
	      String[][] data = {
	              {"sneha@gmail.com","sneha@123","true"},
	              {"1234","34567","false"},
	              {"#$%^", "$%^&","false"}
	          };
	          return data;
	}
}
