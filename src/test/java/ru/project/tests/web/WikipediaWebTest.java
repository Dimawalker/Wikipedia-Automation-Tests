package ru.project.tests.web;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import ru.project.pages.web.WikipediaWebPage;
import ru.project.config.TestConfig;

public class WikipediaWebTest {
    private WebDriver driver;
    private WikipediaWebPage page;

    @BeforeClass public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized", "--disable-notifications");
        driver = new ChromeDriver(options); // Selenium Manager подберёт ChromeDriver автоматически.
        page = new WikipediaWebPage(driver);
    }
    @AfterClass(alwaysRun = true) public void tearDown() { if (driver != null) driver.quit(); }

    @Test public void homePageShowsSearch() {
        page.openHomePage();
        Assert.assertTrue(page.isSearchVisible(), "На главной странице должно быть поле поиска");
    }
    @DataProvider(name = "articleSearches")
    public Object[][] articleSearches() {
        return new Object[][] {{"Selenium (software)", "Selenium (software)"}, {"Web browser", "Web browser"}};
    }

    @Test(dataProvider = "articleSearches")
    public void searchFindsExpectedArticle(String query, String expectedHeading) {
        page.openHomePage(); page.search(query);
        Assert.assertEquals(page.heading(), expectedHeading);
        Assert.assertTrue(page.currentUrl().contains("/wiki/"));
    }
    @Test public void logoReturnsToMainPage() {
        page.openHomePage(); page.search("Web browser");
        page.openMainPageFromLogo();
        Assert.assertTrue(page.isSearchVisible());
        Assert.assertTrue(page.currentUrl().contains(TestConfig.get("web.mainPageUrl", "https://en.wikipedia.org/wiki/Main_Page")));
    }
    @Test public void articleContentsLinkNavigatesToSection() {
        page.openHomePage(); page.search("Selenium (software)");
        page.openContentsSection("History");
        Assert.assertTrue(page.currentUrl().contains("#History"), "URL должен указывать на раздел History");
    }
}
