package com.e2etests.automation.page_objects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.e2etests.automation.utils.Setup;

public class ProductsPage {

	
	@FindBy(how = How.CSS, using = "div.grid")
	public WebElement productsGrid;
	@FindBy(how = How.CSS, using = "div.grid img")
	public static List<WebElement> productImages;

	public ProductsPage() {
		PageFactory.initElements(Setup.getDriver(), this);
	}

	public boolean isOnProductsPage() {
	    String currentUrl = Setup.getDriver().getCurrentUrl();
	    System.out.println("Current URL: " + currentUrl);
	    return currentUrl.contains("products");
	}


	public boolean areProductsVisible() {
	    return !productImages.isEmpty() && productImages.get(0).isDisplayed();
	}
	public void waitForProductsToBeVisible() {
	    WebDriverWait wait = new WebDriverWait(Setup.getDriver(), Duration.ofSeconds(15));
	    wait.until(ExpectedConditions.visibilityOf(productsGrid));
	    System.out.println("Products are visible!");
	}

}
