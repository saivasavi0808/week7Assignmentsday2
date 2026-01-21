package pages;

import org.openqa.selenium.By;

import base.ProjectSpecificMethod;

public class MyHomepageLead extends ProjectSpecificMethod {
	//click on leads
	public MyLeadpage clickLeads() {
		driver.findElement(By.linkText("Leads")).click();
		return new MyLeadpage();
	}

}
