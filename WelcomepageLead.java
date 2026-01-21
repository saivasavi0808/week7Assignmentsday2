package pages;

import org.openqa.selenium.By;

import base.ProjectSpecificMethod;

public class WelcomepageLead extends ProjectSpecificMethod {
	//click on crmsfa
	public MyHomepageLead clickCrmsfa() {
		driver.findElement(By.linkText("CRM/SFA")).click();
		return new MyHomepageLead();
	}

}
