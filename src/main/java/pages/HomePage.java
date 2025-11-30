package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.DriverManager;
import org.openqa.selenium.Keys;

public class HomePage {
    private WebDriver driver;

    private By searchInput = By.id("searchInput");
    private By searchButton = By.cssSelector("button.pure-button");

    public HomePage() {
        this.driver = DriverManager.getDriver();
    }

    public void open() {
        driver.get("https://www.wikipedia.org/");
    }

    public void search(String query) {
    WebElement input = driver.findElement(searchInput);
    input.clear();
    input.sendKeys(query);
    // Submit by pressing ENTER — often more reliable than clicking the button
    input.sendKeys(Keys.ENTER);
}
}
