package ru.hse.heroku.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CheckboxesPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By checkboxes = By.cssSelector("[type=checkbox]");

    public CheckboxesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public List<WebElement> getCheckboxes() {
        return driver.findElements(checkboxes);
    }

    public WebElement getCheckbox(int index) {
        List<WebElement> checkboxesList = getCheckboxes();
        if (index >= 0 && index < checkboxesList.size()) {
            return checkboxesList.get(index);
        }
        return null;
    }

    public void toggleCheckbox(int index) {
        WebElement checkbox = getCheckbox(index);
        if (checkbox != null) {
            checkbox.click();
        }
    }

    public boolean isCheckboxSelected(int index) {
        WebElement checkbox = getCheckbox(index);
        return checkbox != null && checkbox.isSelected();
    }
}