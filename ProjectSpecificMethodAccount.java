package base;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class ProjectSpecificMethodAccount {
	public static ChromeDriver driver;
	
	@BeforeMethod
	public void preconditions() {
	//launch browser
    ChromeOptions opt=new ChromeOptions();
	opt.addArguments("guest");
	driver=new ChromeDriver(opt);
	//load url
	driver.get("http://leaftaps.com/opentaps/");
	//maximize window
	driver.manage().window().maximize();
	//setup waits
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	//@AfterMethod
	//public void postconditions() {
	//close browser
	//driver.quit();
	//}
}
