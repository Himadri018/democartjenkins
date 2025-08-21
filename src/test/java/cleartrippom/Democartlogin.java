package cleartrippom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Democartlogin {
	WebDriver d;
	String e1;

	public Democartlogin(WebDriver d) {
		this.d = d;
		PageFactory.initElements(d, this);
	}
	
	//@FindBy(xpath="//span[text()='My Account']")WebElement gotoMyaccount;
	
	@FindBy(xpath="//a[text()='Log in']")WebElement gotoLogin;
	
	@FindBy(id="Email") WebElement loginEmail;
	
	@FindBy(id="Password") WebElement loginPass;
	
	@FindBy(id="RememberMe") WebElement loginRememberMe;
	
	@FindBy(xpath="//input[@class='button-1 login-button']") WebElement loginBtn;
	
	@FindBy(xpath="(//a[@class='account'])[1]") WebElement loginVerify;
	
	
	public void pageLogin() {
		gotoLogin.click();
	}
	
	public void loginEmail(String s) {
		e1=s;
		loginEmail.sendKeys(s);
	}
	
	public void loginPass(String p) {
		loginPass.sendKeys(p);
	}
	
	public void loginRemember() {
		loginRememberMe.click();
	}
	
	public void loginBtn() {
		loginBtn.click();
	}
	
	public void loginVer() {
		if(e1.equalsIgnoreCase(loginVerify.getText())) {
			System.out.println("Login Successful");
		}
	}
	
}
