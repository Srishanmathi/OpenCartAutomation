
package testCase;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class BaseClass {

    public WebDriver driver;
    public Logger logger;
    public Properties p;

    @BeforeMethod(alwaysRun = true)
    public void browserlaunch() throws IOException {

        logger = LogManager.getLogger(getClass());

        logger.info("***** Browser Launch Started *****");

     // Load config.properties if available
        p = new Properties();

        File configFile = new File(
                "src/test/resources/config.properties");

        if (configFile.exists()) {
            try (FileInputStream fis = new FileInputStream(configFile)) {
                p.load(fis);
            }
        } else {
            logger.info("config.properties not found. Using default values and environment variables.");
        }

        // Environment variable overrides
        String envAppURL = System.getenv("APP_URL");
        String envUsername = System.getenv("TEST_USERNAME");
        String envPassword = System.getenv("TEST_PASSWORD");

        if (envAppURL != null && !envAppURL.trim().isEmpty()) {
            p.setProperty("appURL", envAppURL);
        }

        if (envUsername != null && !envUsername.trim().isEmpty()) {
            p.setProperty("username", envUsername);
        }

        if (envPassword != null && !envPassword.trim().isEmpty()) {
            p.setProperty("password", envPassword);
        }

        // Default app URL
        if (p.getProperty("appURL") == null ||
                p.getProperty("appURL").trim().isEmpty()) {
            p.setProperty("appURL", "https://tutorialsninja.com/demo/");
        }

        String appURL = p.getProperty("appURL");

        if (appURL == null || appURL.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "appURL is missing in config.properties");
        }

        // Chrome options
        ChromeOptions options = new ChromeOptions();

        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--disable-features=PasswordManagerOnboarding");

        options.setExperimentalOption(
                "prefs",
                java.util.Map.of(
                        "credentials_enable_service", false,
                        "profile.password_manager_enabled", false
                )
        );

        // GitHub Actions headless execution
        String githubActions = System.getenv("GITHUB_ACTIONS");

        if ("true".equalsIgnoreCase(githubActions)) {

            options.addArguments("--headless=new");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--disable-gpu");
            options.addArguments("--window-size=1920,1080");

            logger.info("Running in GitHub Actions headless mode");

        } else {

            logger.info("Running in local browser mode");
        }

        // Initialize driver BEFORE using browser methods
        driver = new ChromeDriver(options);

        logger.info("Chrome browser launched successfully");

        // Browser settings
        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));

        driver.manage().timeouts()
                .pageLoadTimeout(Duration.ofSeconds(60));

        if (!"true".equalsIgnoreCase(githubActions)) {
            driver.manage().window().maximize();
        }

        // Open application
        logger.info("Opening application URL: " + appURL);

        driver.get(appURL);

        // Wait until page is loaded
        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));

        wait.until(d ->
                ((JavascriptExecutor) d)
                        .executeScript("return document.readyState")
                        .equals("complete"));

        // Browser details
        logger.info("Current URL: " + driver.getCurrentUrl());

        logger.info("Page Title: " + driver.getTitle());

        String pageSource = driver.getPageSource();

        logger.debug("Page Source: "
                + pageSource.substring(
                        0, Math.min(1000, pageSource.length())));

        System.out.println("Current URL: " + driver.getCurrentUrl());
        System.out.println("Page Title: " + driver.getTitle());

        System.out.println("Page Source: "
                + pageSource.substring(
                        0, Math.min(1000, pageSource.length())));

        logger.info("***** Browser Launch Completed *****");
    }

    // Screenshot method
    public String captureScreen(String testName) {

        if (driver == null) {
            logger.warn("Screenshot not captured. Driver is null.");
            return null;
        }

        try {

            String timestamp = new SimpleDateFormat(
                    "yyyyMMdd_HHmmss").format(new Date());

            String safeTestName = testName.replaceAll(
                    "[^a-zA-Z0-9_-]", "_");

            File screenshotFolder = new File("screenshots");

            if (!screenshotFolder.exists()) {
                screenshotFolder.mkdirs();
            }

            File source = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            File destination = new File(
                    screenshotFolder,
                    safeTestName + "_" + timestamp + ".png");

            Files.copy(
                    source.toPath(),
                    destination.toPath(),
                    StandardCopyOption.REPLACE_EXISTING);

            logger.info("Screenshot saved: "
                    + destination.getAbsolutePath());

            return destination.getAbsolutePath();

        } catch (Exception e) {

            logger.error("Screenshot capture failed", e);

            return null;
        }
    }

    // Screenshot method without test name
    public String captureScreen() {

        return captureScreen("Screenshot");
    }

    // Close browser
    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {

        logger.info("***** Browser Closing Started *****");

        if (driver != null) {

            try {

                driver.quit();

                logger.info("Browser closed successfully");

            } catch (Exception e) {

                logger.error("Error while closing browser", e);

            } finally {

                driver = null;
            }

        } else {

            logger.warn("Driver is already null");
        }

        logger.info("***** Browser Closing Completed *****");
    }
}
