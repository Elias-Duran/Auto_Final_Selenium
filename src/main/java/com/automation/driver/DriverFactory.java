package com.automation.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URI;
import java.util.HashMap;

public class DriverFactory {

    private static WebDriver driver;

    public static void createDriver() {

        String execution = System.getProperty("execution", "local");

        if (execution.equalsIgnoreCase("browserstack")) {
            createBrowserStackDriver();
        } else {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
        }
    }

    private static void createBrowserStackDriver() {

        ChromeOptions options = new ChromeOptions();
        options.setBrowserVersion("latest");

        HashMap<String, Object> browserstackOptions = new HashMap<>();

        browserstackOptions.put("os", "Windows");
        browserstackOptions.put("osVersion", "11");

        browserstackOptions.put("userName", System.getenv("BROWSERSTACK_USERNAME"));

        browserstackOptions.put("accessKey", System.getenv("BROWSERSTACK_ACCESS_KEY"));

        browserstackOptions.put("projectName", "WebAutomationFramework");
        browserstackOptions.put("buildName", "Automatizacion Web");
        browserstackOptions.put("sessionName", "Login Test");

        browserstackOptions.put("video", true);
        browserstackOptions.put("debug", true);
        browserstackOptions.put("networkLogs", true);

        options.setCapability("bstack:options", browserstackOptions);

        try {
            driver = new RemoteWebDriver(URI.create("https://hub.browserstack.com/wd/hub").toURL(), options);
        } catch (Exception e) {
            throw new RuntimeException("Error al conectar con BrowserStack", e);
        }
    }

    public static WebDriver getDriver() {
        return driver;
    }

    public static void quitDriver() {

        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}