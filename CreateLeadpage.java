package pages;

import org.openqa.selenium.By;

import base.ProjectSpecificMethod;

public class CreateLeadpage extends ProjectSpecificMethod {
	//enter company name
	public CreateLeadpage Companyname() {
		driver.findElement(By.id("createLeadForm_companyName")).sendKeys("TestLeaf");
		return this;
	}
	//enter firstname
	public CreateLeadpage Firstname() {
		driver.findElement(By.id("createLeadForm_firstName")).sendKeys("vasavi");
		return this;
	}
	//enter lastname
	public CreateLeadpage Lastname() {
		driver.findElement(By.id("createLeadForm_lastName")).sendKeys("M");
		return this;
	}
	//click on create lead
	public ViewLeadpage clickCreateLead() {
		driver.findElement(By.name("submitButton")).click();
		return new ViewLeadpage();
	}

}
