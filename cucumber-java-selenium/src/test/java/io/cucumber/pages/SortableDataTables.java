 package io.cucumber.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class SortableDataTables extends Page {


    // :not(:last-child) excludes the last column (Action).
    private By tableHeaders = By.cssSelector("#table1 thead th:not(:last-child)");
    private By tableRows = By.cssSelector("#table1 tbody tr");

    public SortableDataTables(ChromeDriver driver) {
        super(driver);
    }

    // Retrieves the table data and returns it as a list of maps.
    public List<Map<String, String>> getExample1Results() {

        // Stores all table header names.
        List<String> headers = new ArrayList<>();

        // Find each table header and add its text to the headers list.
        for (WebElement header : driver.findElements(tableHeaders)) {
            headers.add(header.getText().trim());
        }

        // Stores the extracted data from all table rows.
        List<Map<String, String>> results = new ArrayList<>();

        // Loop through each row in the table body.
        for (WebElement row : driver.findElements(tableRows)) {

            // Find all table cells (td) within the current row.
            List<WebElement> cells = row.findElements(By.tagName("td"));

            // LinkedHashMap stores each column name and its corresponding value.
            Map<String, String> rowData = new LinkedHashMap<>();

            // Match each table header with its corresponding cell value.
            for (int i = 0; i < headers.size(); i++) {
                rowData.put(headers.get(i), cells.get(i).getText().trim());
            }

            // Add the completed row data to the results list.
            results.add(rowData);
        }

        // Return all extracted table data.
        return results;
    }
}
