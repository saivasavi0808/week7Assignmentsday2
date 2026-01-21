package pages;

import org.openqa.selenium.By;

import base.ProjectSpecificMethodAccount;

public class CreateAccountPage extends ProjectSpecificMethodAccount{
	//enter account name
	public CreateAccountPage accountname() {
		driver.findElement(By.id("accountName")).sendKeys("vasu");
		return this;
	}
	//click on create account
	public ViewAccountPage clickCreate() {
		driver.findElement(By.className("smallSubmit")).click();
		return new ViewAccountPage();
	}
	

}
