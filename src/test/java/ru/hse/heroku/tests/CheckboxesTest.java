package ru.hse.heroku.tests;

import org.junit.jupiter.api.Test;
import ru.hse.heroku.base.TestBase;
import ru.hse.heroku.pages.CheckboxesPage;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CheckboxesTest extends TestBase {

    @Test
    void testCheckboxes() {
        driver.get("https://the-internet.herokuapp.com/checkboxes");
        CheckboxesPage page = new CheckboxesPage(driver);
        assertFalse(page.isCheckboxSelected(0));
        page.toggleCheckbox(0);
        assertTrue(page.isCheckboxSelected(0));
        assertTrue(page.isCheckboxSelected(1));
        page.toggleCheckbox(1);
        assertFalse(page.isCheckboxSelected(1));
    }
}