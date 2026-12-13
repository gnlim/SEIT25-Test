package io.cucumber.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Home extends Page {

  // Locator for the homepage heading (h1 element).
  private By title = By.cssSelector("h1");

  // Locator for all links inside unordered lists (ul).
  private By links = By.cssSelector("ul li a");

  public Home(ChromeDriver driver) {
    super(driver);
    System.out.println("Homepage title is : " + getTitle().getText());
  }

  // Finds and returns the homepage heading element.
  public WebElement getTitle() {
    return driver.findElement(title);
  }

  // Finds and returns all links matching the links locator.
  // findElements() returns a List of WebElements.
  public List<WebElement> getLinks() {
    return driver.findElements(links);
  }

  public void clickLink(String linkText) {
    driver.findElement(By.linkText(linkText)).click();
  }

}