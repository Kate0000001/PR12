package ru.hse.heroku.tests;

import org.junit.jupiter.api.Test;
import ru.hse.heroku.base.TestBase;
import ru.hse.heroku.pages.InputsPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class InputsTest extends TestBase {

    @Test
    void testInputs() {
        driver.get("https://the-internet.herokuapp.com/inputs");
        InputsPage page = new InputsPage(driver);
        page.enterText("123");
        assertTrue(page.getInputValue().contains("123"));
        page.pressArrowUp();
        assertTrue(Integer.parseInt(page.getInputValue()) >= 123);
        page.pressArrowDown();
        page.pressArrowDown();
        assertTrue(Integer.parseInt(page.getInputValue()) <= 124);
    }
}