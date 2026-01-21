package testcase;

import org.testng.annotations.Test;
import base.ProjectSpecificMethod;

import pages.LoginpageLead;

public class TC_001_LoginPage extends ProjectSpecificMethod{
	@Test
	public void runCreateLead() throws InterruptedException  {
		
		LoginpageLead lp=new LoginpageLead();
		lp.username().password().clickLogin().clickCrmsfa().clickLeads().clickCreateLead().Companyname()
		.Firstname().Lastname().clickCreateLead().verifyLeads();

 }
}
