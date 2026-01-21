package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import base.ProjectSpecificMethodAccount;

public class ViewAccountPage extends ProjectSpecificMethodAccount {
	//verify account name
	public ViewAccountPage verifyAccname() {
	WebElement acc=driver.findElement(By.xpath("(//span[@class='tabletext'])[3]"));
	String accname=acc.getText();
	System.out.println(accname);
	return this;
	}

}
