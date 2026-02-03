package ru.hse.heroku.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class InputsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By inputField = By.tagName("input");

    public InputsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public WebElement getInputField() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(inputField));
    }

    public void enterText(String text) {
        getInputField().clear();
        getInputField().sendKeys(text);
    }

    public void pressArrowUp() {
        getInputField().sendKeys(Keys.ARROW_UP);
    }

    public void pressArrowDown() {
        getInputField().sendKeys(Keys.ARROW_DOWN);
    }

    public String getInputValue() {
        return getInputField().getAttribute("value");
    }
}