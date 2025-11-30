package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.DriverManager;

import java.time.Duration;

public class SearchResultPage {
    private WebDriver driver;
    private By firstHeading = By.id("firstHeading");

    public SearchResultPage() {
        this.driver = DriverManager.getDriver();
    }

    public String getHeadingText() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstHeading));
        return driver.findElement(firstHeading).getText();
    }
}
