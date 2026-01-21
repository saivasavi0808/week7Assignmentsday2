package pages;

import org.openqa.selenium.By;

import base.ProjectSpecificMethodAccount;

public class MyHomePageAccount extends ProjectSpecificMethodAccount {
	//click on accounts
	public MyAccountPage clickAccount(){
		driver.findElement(By.linkText("Accounts")).click();
		return new MyAccountPage();
		
	}

}
