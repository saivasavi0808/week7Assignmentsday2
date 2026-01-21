package pages;

import org.openqa.selenium.By;

import base.ProjectSpecificMethod;

public class LoginpageLead extends ProjectSpecificMethod {
	//enter username
	public LoginpageLead username() throws InterruptedException {
		Thread.sleep(3000);
		driver.findElement(By.id("username")).sendKeys("democsr2");
		return this;
	}
	//enter password
	public LoginpageLead password() {
		driver.findElement(By.id("password")).sendKeys("crmsfa");
		return this;
	}
	//click on login
	public WelcomepageLead clickLogin() {
		driver.findElement(By.className("decorativeSubmit")).click();
		return new WelcomepageLead();
	}

}
