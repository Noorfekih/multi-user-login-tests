package com.e2etests.automation.step_definitions;

import java.io.IOException;
import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.e2etests.automation.page_objects.BulkLoginManagerPage;
import com.e2etests.automation.page_objects.AuthentificationPage;
import com.e2etests.automation.page_objects.ProductsPage;
import com.e2etests.automation.utils.ConfigFileReader;
import com.e2etests.automation.utils.Setup;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class AuthentificationStepDef {

	private AuthentificationPage authentificationPage;
	private ProductsPage productsPage;
	private BulkLoginManagerPage bulkLoginManager;
	private ConfigFileReader configFileReader;

	public AuthentificationStepDef() throws IOException {
		this.authentificationPage = new AuthentificationPage();
		this.productsPage = new ProductsPage();
		this.configFileReader = new ConfigFileReader();
		this.bulkLoginManager = new BulkLoginManagerPage("results.csv");
	}

	@Given("je me connecte sur l application Atoll Palme avec Email {string} et Password {string}")
	public void jeMeConnecteSurLApplicationAtollPalmeAvecEmailEtPassword(String email, String pwd) {
		authentificationPage.login(email, pwd);

	}

	@Given("je me connecte sur l application Atoll Palme avec un Email et un Password")
	public void jeMeConnecteSurLApplicationAtollPalmeAvecUnEmailEtUnPassword() throws Exception {

		bulkLoginManager.loginUsersInRange(configFileReader.getProperties("users.path"), "Sheet1", 1, 10);
		bulkLoginManager.closeCsv();
	} 

	@Then("je me redirige vers la page products")
	public void jeMeRedirigeVersLaPageProducts() {
		WebDriverWait wait = new WebDriverWait(Setup.getDriver(), Duration.ofSeconds(15));
		wait.until(ExpectedConditions.urlContains("products"));
		Assert.assertTrue("L'utilisateur n'est pas redirigé vers la page Products", productsPage.isOnProductsPage());
	}

}
