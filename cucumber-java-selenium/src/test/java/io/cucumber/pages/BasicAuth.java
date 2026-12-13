package io.cucumber.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

public class BasicAuth extends Page {

    public BasicAuth(ChromeDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//*[@id='content']//p")
    private WebElement confirmationMessage;

    public void enterCredentials(String username, String password) {

        try {
            Robot robot = new Robot();

            // Type username
            typeText(robot, username);

            // Move to password field
            robot.keyPress(KeyEvent.VK_TAB);
            robot.keyRelease(KeyEvent.VK_TAB);

            // Type password
            typeText(robot, password);

            // Move to Sign In button and click it
            robot.keyPress(KeyEvent.VK_TAB);
            robot.keyRelease(KeyEvent.VK_TAB);

            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);

        } catch (AWTException e) {
            throw new RuntimeException("Unable to enter Basic Auth credentials", e);
        }
    }

    private void typeText(Robot robot, String text) {
        for (char character : text.toCharArray()) {
            int keyCode = KeyEvent.getExtendedKeyCodeForChar(character);

            robot.keyPress(keyCode);
            robot.keyRelease(keyCode);
            robot.delay(100);
        }
    }

    public String waitForConfMsg() {
        waitUntilElementVisible(confirmationMessage);
        return confirmationMessage.getText();
    }
}