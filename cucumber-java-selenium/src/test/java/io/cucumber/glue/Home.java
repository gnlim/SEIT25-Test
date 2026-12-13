
package io.cucumber.glue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.datatable.DataTable;
import io.cucumber.core.Context;
import io.cucumber.core.Manager;
import org.openqa.selenium.WebElement;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.List;
import java.util.Map;
import org.openqa.selenium.HasAuthentication;
import org.openqa.selenium.UsernameAndPassword;

public class Home extends Context {

  public Home(Manager manager) {
    super(manager);
  }

  @Given("the page {string} is opened")
  public void thePageIsOpened(String url) {

    // Navigate to the URL using Selenium WebDriver.
    getDriver().get(url);

    System.out.println("Opened page: " + url);
  }

  @Then("the links examples should be displayed")
  public void homepageShouldDisplayTheLinks(DataTable dataTable) {

    // Convert the Gherkin DataTable into a List of expected link names.
    List<String> expectedLinks = dataTable.asList(String.class);

    // Create the Home Page Object to access homepage elements and actions.
    io.cucumber.pages.Home homePage =
            new io.cucumber.pages.Home(getDriver());

    // Retrieve all link elements from the homepage.
    List<WebElement> actualLinks = homePage.getLinks();

    // Extract the visible text from each link and remove extra whitespace.
    List<String> actualLinkTexts = actualLinks.stream()
            .map(link -> link.getText().trim())
            .toList();

    // Check that every expected link exists in the actual homepage links.
    for (String expectedLink : expectedLinks) {

      assertTrue(
              actualLinkTexts.contains(expectedLink),
              "Expected link was not found: " + expectedLink
      );
    }
  }

  @When("the {string} link is clicked")
  public void theLinkIsClicked(String linkText) {

    // Create the Home Page Object to interact with homepage links.
    io.cucumber.pages.Home homePage =
            new io.cucumber.pages.Home(getDriver());

    // Find and click the link matching the provided text.
    homePage.clickLink(linkText);
  }
  @And("the username {string} and password {string} is supplied")
  public void credentialsAreSupplied(String username, String password) {

    io.cucumber.pages.BasicAuth basicAuth =
            new io.cucumber.pages.BasicAuth(getDriver());

    basicAuth.enterCredentials(username, password);
  }

  @Then("{string} should be displayed")
  public void messageShouldBeDisplayed(String expectedMessage) {

    // Create the BasicAuth Page Object to retrieve the displayed message.
    io.cucumber.pages.BasicAuth basicAuth =
            new io.cucumber.pages.BasicAuth(getDriver());

    // Check whether the actual message contains the expected text.
    assertTrue(
            basicAuth.waitForConfMsg().contains(expectedMessage),
            expectedMessage + " message was not displayed"
    );
  }

  @Then("{string} table should be displayed with the following results")
  public void tableShouldBeDisplayedWithExpectedResults(
          String tableName, DataTable dataTable) {

    // Convert the Gherkin DataTable into a List of Maps.
    // Each Map represents one row, with column headers as keys and cell values as values.
    List<Map<String, String>> expectedResults =
            dataTable.asMaps(String.class, String.class);

    // Create the SortableDataTables Page Object to retrieve table information.
    io.cucumber.pages.SortableDataTables sortableDataTables =
            new io.cucumber.pages.SortableDataTables(getDriver());

    // Retrieve the actual table results from the webpage.
    List<Map<String, String>> actualResults =
            sortableDataTables.getExample1Results();

    // Compare the expected table data with the actual table data.
    // The assertion checks the rows, columns, and their values.
    assertEquals(
            expectedResults,
            actualResults,
            tableName + " table does not match the expected results"
    );
  }
}
