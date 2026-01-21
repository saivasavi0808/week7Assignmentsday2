package pages;
import org.openqa.selenium.By;
import base.ProjectSpecificMethodAccount;

public class LoginPageAccount extends ProjectSpecificMethodAccount {
	//enter username
	public LoginPageAccount username() throws InterruptedException {
		Thread.sleep(3000);
		driver.findElement(By.id("username")).sendKeys("democsr2");
		return this;
	}
	//enter password
	public LoginPageAccount password() {
		driver.findElement(By.id("password")).sendKeys("crmsfa");
		return this;
	}
	//click on login
	public WelcomePageAccount clickLogin() {
		driver.findElement(By.className("decorativeSubmit")).click();
		return new WelcomePageAccount();
	}

}
