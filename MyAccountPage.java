package pages;

import org.openqa.selenium.By;

import base.ProjectSpecificMethodAccount;

public class MyAccountPage extends ProjectSpecificMethodAccount {
	//click on create account
	public CreateAccountPage CreateAccount(){
		driver.findElement(By.partialLinkText("Create Account")).click();
		return new CreateAccountPage();
		
	}

}
