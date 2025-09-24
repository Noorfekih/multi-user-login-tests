package com.e2etests.automation.page_objects;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.e2etests.automation.utils.ConfigFileReader;
import com.e2etests.automation.utils.Setup;

public class AuthentificationPage {

	private ConfigFileReader configFileReader;

	@FindBy(how = How.NAME, using = "email")
	public WebElement userName;

	@FindBy(how = How.NAME, using = "password")
	public WebElement password;

	@FindBy(how = How.CSS, using = "button[type='submit']")
	public WebElement btnLogin;

	public AuthentificationPage() {
		PageFactory.initElements(Setup.getDriver(), this);
		this.configFileReader = new ConfigFileReader();
		Setup.getDriver().get(configFileReader.getProperties("home.url"));
	}

	/** Login simple */
	public void login(String email, String pwd) {

		WebDriverWait wait = new WebDriverWait(Setup.getDriver(), Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(userName));

		userName.clear();
		userName.sendKeys(email);

		password.clear();
		password.sendKeys(pwd);

		btnLogin.click();
	}

	public void forceLogout() {
		try {
			// Supprimer cookies
			Setup.getDriver().manage().deleteAllCookies();

			// Supprimer localStorage + sessionStorage aussi (au cas où)
			((JavascriptExecutor) Setup.getDriver()).executeScript("window.localStorage.clear();");
			((JavascriptExecutor) Setup.getDriver()).executeScript("window.sessionStorage.clear();");

			// Rafraîchir la page
			Setup.getDriver().navigate().refresh();

		} catch (Exception e) {
		}
	}

}