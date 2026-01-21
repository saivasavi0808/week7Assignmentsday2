package testcase;

import org.testng.annotations.Test;

import base.ProjectSpecificMethodAccount;
import pages.LoginPageAccount;


public class TC_002_LoginPage extends ProjectSpecificMethodAccount{
	@Test
	public void runCreateAccount() throws InterruptedException  {
		
		LoginPageAccount lp=new LoginPageAccount();
		lp.username().password().clickLogin().clickCrmsfa().clickAccount().CreateAccount().accountname().clickCreate().verifyAccname();

   }
}
