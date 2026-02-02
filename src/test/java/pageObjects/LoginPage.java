package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//input[@id='email']")
	WebElement EmailAddress;

	@FindBy(xpath = "//input[@id='password']")
	WebElement Password;

	@FindBy(xpath = "//button[@type='submit']")
	WebElement btnSinup;


	public void setEmail(String email) {
		EmailAddress.sendKeys(email);
	}

	public void setPassword(String pwd) {
		Password.sendKeys(pwd);
	}

	public void clickLogin() {
		btnSinup.click();
	}

	
	
	
}
