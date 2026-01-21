package pages;

import org.openqa.selenium.By;

import base.ProjectSpecificMethodAccount;

public class WelcomePageAccount extends ProjectSpecificMethodAccount {
	//click on crmsfa
		public MyHomePageAccount clickCrmsfa() {
			driver.findElement(By.linkText("CRM/SFA")).click();
			return new MyHomePageAccount();
		}

}
