package ru.hse.heroku.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class TyposPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By paragraphs = By.tagName("p");

    public TyposPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public List<WebElement> getParagraphs() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(paragraphs));
    }

    public String getParagraphText(int index) {
        List<WebElement> paragraphsList = getParagraphs();
        if (index >= 0 && index < paragraphsList.size()) {
            return paragraphsList.get(index).getText();
        }
        return "";
    }
}