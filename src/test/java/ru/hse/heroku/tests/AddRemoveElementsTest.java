package ru.hse.heroku.tests;

import org.junit.jupiter.api.Test;
import ru.hse.heroku.base.TestBase;
import ru.hse.heroku.pages.AddRemoveElementsPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AddRemoveElementsTest extends TestBase {

    @Test
    void testAddAndRemoveElements() {
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");
        AddRemoveElementsPage page = new AddRemoveElementsPage(driver);
        page.clickAddElement();
        page.clickAddElement();
        assertEquals(2, page.getDeleteButtonsCount());
        page.clickDelete();
        assertEquals(1, page.getDeleteButtonsCount());
    }
}