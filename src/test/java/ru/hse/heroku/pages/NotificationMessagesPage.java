package ru.hse.heroku.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class NotificationMessagesPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By clickHereLink = By.linkText("Click here");
    private By notification = By.id("flash");

    public NotificationMessagesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickHere() {
        driver.findElement(clickHereLink).click();
    }

    public String getNotificationText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(notification)).getText().trim();
    }

    public boolean isNotificationDisplayed() {
        try {
            return driver.findElement(notification).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}