package ru.hse.heroku.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class AddRemoveElementsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By addElementButton = By.xpath("//button[text()='Add Element']");
    private By deleteButton = By.xpath("//button[text()='Delete']");

    public AddRemoveElementsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickAddElement() {
        wait.until(ExpectedConditions.elementToBeClickable(addElementButton)).click();
    }

    public void clickDelete() {
        if (!getDeleteButtons().isEmpty()) {
            getDeleteButtons().get(0).click();
        }
    }

    public List<WebElement> getDeleteButtons() {
        return driver.findElements(deleteButton);
    }

    public int getDeleteButtonsCount() {
        return getDeleteButtons().size();
    }
}