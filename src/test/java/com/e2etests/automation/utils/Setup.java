package com.e2etests.automation.utils;

import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;

import io.cucumber.java.Before;

public class Setup {

	private static WebDriver driver;
/**
 * * This method is used to open browser. This method is called before the
	 * invocation of each test method in the given class. In this method we need to
	 * pass browser name which will invoke the respective driver.
	 * @throws MalformedURLException the malformed URL exception
	 * @Before Methods annotated with @Before will execute before every scenario. 
 * **/
	@Before
	public void setWebDriver() {
		String browser = System.getProperty("browser");
		if (browser == null) {
			browser = "chrome";
		}
		switch (browser) {

		case "chrome":
		    ChromeOptions chromeoptions = new ChromeOptions();
		    chromeoptions.addArguments("--remote-allow-origins=*");
		    // 🔽 Désactivation du gestionnaire de mots de passe et popups
		    chromeoptions.addArguments("--disable-popup-blocking");
		    chromeoptions.addArguments("--disable-features=PasswordManagerEnabled,AutofillEnableAccountStorage");
		    chromeoptions.addArguments("--disable-password-manager-reauth");
		    
		    driver = new ChromeDriver(chromeoptions);
		    driver.manage().window().maximize();
		    break;


		case "firefox":
			FirefoxProfile firefoxprofile = new FirefoxProfile();
			FirefoxOptions firefoxoptions = new FirefoxOptions();
			firefoxoptions.setCapability("platform", Platform.WIN10);
			firefoxoptions.setProfile(firefoxprofile);
			driver = new FirefoxDriver(firefoxoptions);
			driver.manage().window().maximize();
			break;

		default:
			throw new IllegalArgumentException("Browser\"" + browser + "\"is not supported.");

		}

	}
	 /** Initialise un nouveau driver selon le navigateur choisi */
    public static void initDriver() {
        String browser = System.getProperty("browser");
        if (browser == null) {
            browser = "chrome";
        }

        switch (browser) {
        case "chrome":
            ChromeOptions chromeOptions = new ChromeOptions();
            chromeOptions.addArguments("--remote-allow-origins=*");
            // 🔽 Désactivation du gestionnaire de mots de passe et popups
            chromeOptions.addArguments("--disable-popup-blocking");
            chromeOptions.addArguments("--disable-features=PasswordManagerEnabled,AutofillEnableAccountStorage");
            chromeOptions.addArguments("--disable-password-manager-reauth");
            
            driver = new ChromeDriver(chromeOptions);
            driver.manage().window().maximize();
            break;


            case "firefox":
                FirefoxProfile firefoxProfile = new FirefoxProfile();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                firefoxOptions.setCapability("platform", Platform.WIN10);
                firefoxOptions.setProfile(firefoxProfile);
                driver = new FirefoxDriver(firefoxOptions);
                driver.manage().window().maximize();
                break;

            default:
                throw new IllegalArgumentException("Browser \"" + browser + "\" is not supported.");
        }
    }

	/** Ferme et réinitialise le driver */
	public static void resetDriver() {
	    if (driver != null) {
	        driver.quit();
	        driver = null;
	    }
	    initDriver();
	}

	/* Getter */
	public static WebDriver getDriver() {
		return driver;
	}

}
