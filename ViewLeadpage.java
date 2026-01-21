package pages;

import org.openqa.selenium.By;

import base.ProjectSpecificMethod;

public class ViewLeadpage extends ProjectSpecificMethod {
	public ViewLeadpage verifyLeads() {
		String text = driver.findElement(By.id("viewLead_firstName_sp")).getText();
		if (text.contains("vasavi")) {
			System.out.println("text matched");
		} else {
			System.out.println("text is not matched");
		}
		return this;
	}

}
