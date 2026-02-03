package ru.hse.heroku.tests;

import org.junit.jupiter.api.Test;
import ru.hse.heroku.base.TestBase;
import ru.hse.heroku.pages.HoversPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class HoversTest extends TestBase {

    @Test
    void testHovers() {
        driver.get("https://the-internet.herokuapp.com/hovers");
        HoversPage page = new HoversPage(driver);
        for (int i = 0; i < 3; i++) {
            page.hoverOverProfile(i);
            String profileName = page.getProfileName(i);
            assertTrue(profileName.contains("user" + (i + 1)));
            page.clickProfileLink(i);
            assertTrue(driver.getTitle().contains("Not Found") == false);
            driver.navigate().back();
        }
    }
}