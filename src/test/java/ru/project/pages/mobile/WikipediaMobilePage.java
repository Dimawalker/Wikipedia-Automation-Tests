package ru.project.pages.mobile;

import java.time.Duration;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WikipediaMobilePage {
    private final AndroidDriver driver;
    private final WebDriverWait wait;
    private final By searchContainer = By.id("org.wikipedia:id/search_container");
    public WikipediaMobilePage(AndroidDriver driver) { this.driver = driver; this.wait = new WebDriverWait(driver, Duration.ofSeconds(20)); }
    public boolean isHomeVisible() { return wait.until(ExpectedConditions.visibilityOfElementLocated(searchContainer)).isDisplayed(); }
    public void search(String query) {
        wait.until(ExpectedConditions.elementToBeClickable(searchContainer)).click();
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("org.wikipedia:id/search_src_text")));
        input.sendKeys(query);
    }
    public void openFirstResult() {
        wait.until(ExpectedConditions.elementToBeClickable(By.id("org.wikipedia:id/page_list_item_title"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("org.wikipedia:id/view_page_title_text")));
    }
    public String articleTitle() { return wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("org.wikipedia:id/view_page_title_text"))).getText(); }
    public void scrollArticle() {
        driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("org.wikipedia:id/page_web_view")));
    }
    public boolean articleBodyVisible() { return !driver.findElements(By.id("org.wikipedia:id/page_web_view")).isEmpty(); }
}
