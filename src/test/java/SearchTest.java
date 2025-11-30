package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SearchResultPage;

public class SearchTest extends BaseTest {

    @Test
    public void wikipediaSearchTest() {
        HomePage home = new HomePage();
        home.open();
        home.search("Selenium (software)");

        SearchResultPage result = new SearchResultPage();
        String heading = result.getHeadingText();

        System.out.println("Heading found: " + heading);
        Assert.assertTrue(heading.toLowerCase().contains("selenium"), "Heading does not contain expected word.");
    }
}
