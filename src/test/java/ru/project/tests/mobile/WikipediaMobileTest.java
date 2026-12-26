package ru.project.tests.mobile;

import java.net.URL;
import java.nio.file.Path;
import java.time.Duration;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import ru.project.pages.mobile.WikipediaMobilePage;
import ru.project.config.TestConfig;

public class WikipediaMobileTest {
    private AndroidDriver driver;
    private WikipediaMobilePage page;
    @BeforeMethod public void setUp() throws Exception {
        String server = TestConfig.get("appium.url", "http://127.0.0.1:4723");
        String apk = TestConfig.get("appium.app", "");
        UiAutomator2Options options = new UiAutomator2Options().setDeviceName(TestConfig.get("appium.device", "Android Emulator"))
                .setAppPackage("org.wikipedia").setAppActivity(".main.MainActivity").setNoReset(true).setNewCommandTimeout(Duration.ofSeconds(120));
        if (!apk.isBlank()) {
            Path apkPath = Path.of(apk);
            options.setApp((apkPath.isAbsolute() ? apkPath : Path.of(System.getProperty("user.dir")).resolve(apkPath)).normalize().toString());
        }
        driver = new AndroidDriver(new URL(server), options);
        page = new WikipediaMobilePage(driver);
    }
    @AfterMethod(alwaysRun = true) public void tearDown() { if (driver != null) driver.quit(); }
    @Test public void homeScreenIsDisplayed() { Assert.assertTrue(page.isHomeVisible(), "Главный экран Wikipedia должен отображаться"); }
    @Test public void searchOpensCorrectArticle() {
        page.isHomeVisible(); page.search("Selenium (software)"); page.openFirstResult();
        Assert.assertTrue(page.articleTitle().contains("Selenium"), "Заголовок открытой статьи должен содержать Selenium");
    }
    @Test public void articleCanBeScrolled() {
        page.isHomeVisible(); page.search("Selenium (software)"); page.openFirstResult();
        page.scrollArticle(); Assert.assertTrue(page.articleBodyVisible(), "Тело статьи должно оставаться доступным после прокрутки");
    }
}
