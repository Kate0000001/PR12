package ru.hse.heroku.tests;

import org.junit.jupiter.api.Test;
import ru.hse.heroku.base.TestBase;
import ru.hse.heroku.pages.NotificationMessagesPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class NotificationMessagesTest extends TestBase {

    @Test
    void testNotificationMessages() {
        driver.get("https://the-internet.herokuapp.com/notification_message");
        NotificationMessagesPage page = new NotificationMessagesPage(driver);
        for (int i = 0; i < 3; i++) {
            page.clickHere();
            String notification = page.getNotificationText();

            assertTrue(
                    notification.contains("Action successful") ||
                            notification.contains("Action unsuccesful") || // Опечатка на сайте
                            notification.contains("Action unsuccessful")
            );
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}