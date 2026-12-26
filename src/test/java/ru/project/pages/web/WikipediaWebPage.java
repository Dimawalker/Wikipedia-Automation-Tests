package ru.project.pages.web;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.project.config.TestConfig;

public class WikipediaWebPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By searchInput = By.id("searchInput");
    private final By firstHeading = By.id("firstHeading");

    public WikipediaWebPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openHomePage() { driver.get(TestConfig.get("web.mainPageUrl", "https://en.wikipedia.org/wiki/Main_Page")); }
    public boolean isSearchVisible() { return wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput)).isDisplayed(); }
    public void search(String query) {
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(searchInput));
        input.clear(); input.sendKeys(query, Keys.ENTER);
        wait.until(ExpectedConditions.or(ExpectedConditions.urlContains("/wiki/"), ExpectedConditions.presenceOfElementLocated(By.cssSelector(".mw-search-results"))));
    }
    public String heading() { return wait.until(ExpectedConditions.visibilityOfElementLocated(firstHeading)).getText(); }
    public void openMainPageFromLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a.mw-logo"))).click();
        wait.until(ExpectedConditions.urlContains("/wiki/Main_Page"));
    }
    public void openContentsSection(String sectionId) {
        By link = By.cssSelector("#mw-panel-toc a[href='#" + sectionId + "']");
        wait.until(ExpectedConditions.elementToBeClickable(link)).click();
        wait.until(ExpectedConditions.urlContains("#" + sectionId));
    }
    public String currentUrl() { return driver.getCurrentUrl(); }
}
