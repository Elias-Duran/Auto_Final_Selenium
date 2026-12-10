package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By usuario = By.id("user-name");
    private By password = By.id("password");
    private By botonLogin = By.id("login-button");

    public LoginPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void ingresarUsuario(String nombreUsuario){
        WebElement campo = wait.until(ExpectedConditions.visibilityOfElementLocated(usuario));
        campo.clear();
        campo.sendKeys(nombreUsuario);
    }
    public void ingresarPassword(String contrasena){
        WebElement campo = wait.until(ExpectedConditions.visibilityOfElementLocated(password));
        campo.clear();
        campo.sendKeys(contrasena);
    }
    public void presionarLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(botonLogin)).click();
    }
}
