package tests;

import base.BaseTest;
import pages.LoginPage;
import utils.AssertUtil;
import utils.ConfigReader;
import utils.ExcelUtil;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.testng.annotations.*;
import java.time.Duration;

public class AlertTest extends BaseTest {

    WebDriver driver;
    WebDriverWait wait;
    LoginPage page;
    ExcelUtil excel;

    String browser;
    String url;

    @BeforeMethod
    public void setUp() {

        ConfigReader.loadConfig();

        browser = ConfigReader.getProperty("browser");
        url = ConfigReader.getProperty("url");

        setup(browser);
        driver = getDriver();

        loadUrl(url);

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        page = new LoginPage(driver);

        // Load Excel from resources
        excel = new ExcelUtil("testdata.xlsx");
    }

    @Test
    public void testAlertHandlingUsingExcel() {

        try {
            // Step 1
            System.out.println("Step 1: Already on Login Page");

            // Step 2: Click Sign In button using POM
            System.out.println("Step 2: Click Sign In Button");

            WebElement signInBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(page.getSignInBtn()));

            signInBtn.click();

            // Step 3: Handle Alert 1
            System.out.println("Step 3: Handle Alert 1");
            handleAlertFromExcel(0);

            // Step 4: Click Forgot Password
            System.out.println("Step 4: Click Forgot Password");

            WebElement forgotPwd = wait.until(
                    ExpectedConditions.elementToBeClickable(By.partialLinkText("Forgot")));

            forgotPwd.click();

            // Step 5: Click Next
            System.out.println("Step 5: Click Next");

            WebElement nextBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(By.name("next")));

            nextBtn.click();

            // Step 6: Handle Alert 2
            System.out.println("Step 6: Handle Alert 2");
            handleAlertFromExcel(1);

            // Step 7: Navigate Back
            System.out.println("Step 7: Navigate Back");
            driver.navigate().back();

            String parent = driver.getWindowHandle();

            // Step 8: Scroll + Click Privacy Policy
            System.out.println("Step 8: Click Privacy Policy");

            WebElement privacy = wait.until(
                    ExpectedConditions.visibilityOf(page.getPrivacyPolicyElement()));

            // Scroll into view
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView(true);", privacy);

            // JS Click (fix for intercepted click)
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", privacy);

            // Step 9: Window Handling
            wait.until(ExpectedConditions.numberOfWindowsToBe(2));

            for (String win : driver.getWindowHandles()) {
                if (!win.equals(parent)) {
                    driver.switchTo().window(win);
                    break;
                }
            }

            String title = driver.getTitle();
            AssertUtil.assertNotEmpty(title, "New tab not opened");

            driver.close();
            driver.switchTo().window(parent);

        } catch (Exception e) {
            e.printStackTrace();
            AssertUtil.failTest("Test failed: " + e.getMessage());
        }
    }

    // ALERT HANDLER METHOD
    public void handleAlertFromExcel(int row) {

        try {
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());

            String actualText = alert.getText();

            //  Skip header row
            String expectedText = excel.getData(row + 1, 1);

            System.out.println("Actual Alert: " + actualText);
            System.out.println("Expected Alert: " + expectedText);

            AssertUtil.assertTextContains(actualText, expectedText,
                    "Alert mismatch at row: " + row);

            alert.accept();

        } catch (TimeoutException e) {
            AssertUtil.failTest("Alert not displayed for row: " + row);
        }
    }

    @AfterMethod
    public void tearDown() {
        quitBrowser();
    }
}