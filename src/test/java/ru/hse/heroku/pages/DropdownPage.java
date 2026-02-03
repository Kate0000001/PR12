package ru.hse.heroku.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class DropdownPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By dropdown = By.id("dropdown");

    public DropdownPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public Select getDropdown() {
        return new Select(driver.findElement(dropdown));
    }

    public List<WebElement> getAllOptions() {
        return getDropdown().getOptions();
    }

    public void selectOptionByIndex(int index) {
        getDropdown().selectByIndex(index);
    }

    public void selectOptionByValue(String value) {
        getDropdown().selectByValue(value);
    }

    public String getSelectedOptionText() {
        return getDropdown().getFirstSelectedOption().getText();
    }
}