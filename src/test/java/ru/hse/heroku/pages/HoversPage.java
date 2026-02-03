package ru.hse.heroku.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HoversPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private Actions actions;

    private By profileImages = By.cssSelector(".figure");
    private By profileName = By.cssSelector(".figcaption h5");
    private By profileLink = By.cssSelector(".figcaption a");

    public HoversPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);
    }

    public List<WebElement> getProfileImages() {
        return driver.findElements(profileImages);
    }

    public void hoverOverProfile(int index) {
        List<WebElement> profiles = getProfileImages();
        if (index >= 0 && index < profiles.size()) {
            actions.moveToElement(profiles.get(index)).perform();
        }
    }

    public String getProfileName(int index) {
        List<WebElement> profiles = getProfileImages();
        if (index >= 0 && index < profiles.size()) {
            return profiles.get(index).findElement(profileName).getText();
        }
        return "";
    }

    public void clickProfileLink(int index) {
        List<WebElement> profiles = getProfileImages();
        if (index >= 0 && index < profiles.size()) {
            profiles.get(index).findElement(profileLink).click();
        }
    }
}