import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.File;
import java.util.List;

public class CheckBoxAndRadioButton {
    protected WebDriver driver = new ChromeDriver();

    @BeforeClass
    public void beforeClass() {
        driver.get(new File("src/main/resources/selenium-practice.html").toURI().toString());
    }

    @Test
    void isCheckBoxDisplayed() {
        checkbox("java").isDisplayed();
    }

    @Test
    void isCheckBoxChecked() {
        checkbox("java").isSelected();
    }

    @Test
    void checkAllCheckBoxes() {
        List<WebElement> checkboxes = driver.findElements(By.cssSelector("input[type='checkbox']"));
        for (WebElement checkbox : checkboxes) {
            if ("java".equals(checkbox.getAttribute("value"))) {
                continue;
            }
            if (!checkbox.isSelected()) {
                checkbox.click();
            }
        }
    }

    @Test
    void selectMidRadioButton() {
        selectRadioButton("mid");
    }

    private void selectRadioButton(String value) {
        WebElement radioButton = driver.findElement(
                By.cssSelector("input[type='radio'][name='level'][value='" + value + "']"));
        if (!radioButton.isSelected()) {
            radioButton.click();
        }
    }

    private WebElement checkbox(String value) {
        return driver.findElement(
                By.cssSelector("input[type='checkbox'][name='skill'][value='" + value + "']"));
    }
}
