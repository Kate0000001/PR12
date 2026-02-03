package ru.hse.heroku.tests;

import org.junit.jupiter.api.Test;
import ru.hse.heroku.base.TestBase;
import ru.hse.heroku.pages.TyposPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TyposTest extends TestBase {

    @Test
    void testTypos() {
        driver.get("https://the-internet.herokuapp.com/typos");
        TyposPage page = new TyposPage(driver);
        String paragraphText = page.getParagraphText(1);
        assertTrue(
                paragraphText.contains("Sometimes you'll see a typo") ||
                        paragraphText.contains("Sometimes you'll see a typo,")
        );
    }
}