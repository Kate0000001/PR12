package ru.hse.heroku.tests;

import org.junit.jupiter.api.Test;
import ru.hse.heroku.base.TestBase;
import ru.hse.heroku.pages.DropdownPage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DropdownTest extends TestBase {

    @Test
    void testDropdown() {
        driver.get("https://the-internet.herokuapp.com/dropdown");
        DropdownPage page = new DropdownPage(driver);
        assertTrue(page.getAllOptions().size() >= 2);
        page.selectOptionByIndex(1);
        assertEquals("Option 1", page.getSelectedOptionText());
        page.selectOptionByValue("2");
        assertEquals("Option 2", page.getSelectedOptionText());
    }
}