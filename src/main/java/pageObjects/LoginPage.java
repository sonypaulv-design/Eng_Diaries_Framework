package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
public class LoginPage {
	//private static final Logger logger =
		//	LogManager.getLogger(LoginPage.class);

	WebDriver driver;
By signUpAndInBtn=By.xpath("//button[text()='Sign In / Sign Up']");
By loginbtn=By.xpath("//button[text()='Login']");
By email=By.xpath("//input[@id='input-Email']");
By password=By.id("input-Password");
By submitBtn=By.xpath("//button[text()='Sign in']");
By loginText=By.xpath("(//div[@class='relative'])[3]");
public LoginPage(WebDriver driver) {

	this.driver = driver;
}
public WebElement getSignUpAndInBtn() {
	return driver.findElement(signUpAndInBtn);
}
public WebElement getLoginbtn() {
	//logger.debug("LOGS ARE WORKING");
	return driver.findElement(loginbtn);
}
public WebElement getEmail() {
	return driver.findElement(email);
}
public WebElement getPassword() {
	return driver.findElement(password);
}
public WebElement getSubmitBtn() {
	return driver.findElement(submitBtn);
}

public WebElement getLoginText() {
		return driver.findElement(this.loginText);
	}


}
