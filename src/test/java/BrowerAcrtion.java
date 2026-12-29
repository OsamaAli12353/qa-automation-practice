import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.io.File;
import java.time.Duration;

public class BrowerAcrtion {
    @Test
    public void openChrome() {
        WebDriver driver = new ChromeDriver();
        driver.get(new File("src/main/resources/selenium-practice.html")
                .toURI().toString());

    }

    @Test
    public void FillForm() {
        WebDriver driver = new ChromeDriver();
        driver.get(new File("src/main/resources/selenium-practice.html")
                .toURI().toString());
        WebElement button = driver.findElement(
                By.id("load")
        );

        button.click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement message = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("result"))
        );

        System.out.println(message.getText());
    }

}
