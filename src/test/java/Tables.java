import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.File;
import java.util.List;

public class Tables {
    protected WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();

        driver.get(new File("src/main/resources/selenium-practice.html")
                .toURI().toString());
    }

    @Test
    public void verifyTableIsDisplayed() {
        Assert.assertTrue(getUsersTable().isDisplayed(), "Users table should be displayed");
    }

    @Test
    public void countTotalRows() {
        List<WebElement> rows = getUsersTable().findElements(By.tagName("tr"));
        System.out.println("Total rows (including header): " + rows.size());
    }

    @Test
    public void countTotalColumns() {
        WebElement usersTable = getUsersTable();
        List<WebElement> rows = usersTable.findElements(By.tagName("tr"));
        List<WebElement> columns = rows.getFirst().findElements(By.cssSelector("th, td"));
        System.out.println("Total columns: " + columns.size());
    }

    @Test
    public void getAllColumnHeaders() {
        List<WebElement> headers = getUsersTable().findElements(By.cssSelector("th"));
        for (WebElement header : headers) {
            System.out.println(header.getText());
        }
    }

    @Test
    public void printAllTableData() {
        List<WebElement> rows = getUsersTable().findElements(By.tagName("tr"));
        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.cssSelector("th, td"));
            StringBuilder rowData = new StringBuilder();
            for (WebElement cell : cells) {
                if (!rowData.isEmpty()) {
                    rowData.append(" | ");
                }
                rowData.append(cell.getText());
            }
            System.out.println(rowData);
        }
    }

    private WebElement getUsersTable() {
        return driver.findElement(By.id("users"));
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

}
