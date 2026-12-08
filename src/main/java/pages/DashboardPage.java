package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the ERPNext Desk / Dashboard after login.
 */
public class DashboardPage extends BasePage {

    private final By navbar = By.cssSelector("header.navbar");
    private final By workspaceHeading = By.cssSelector(".page-head .title-text");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoggedIn() {
        try {
            wait.until(d -> d.getCurrentUrl().contains("/app"));
            return isDisplayed(navbar);
        } catch (Exception e) {
            return false;
        }
    }

    public String getWorkspaceHeading() {
        return waitForVisible(workspaceHeading).getText().trim();
    }

    public void navigateToModule(String baseUrl, String modulePath, String moduleName) {
        String url = baseUrl + modulePath;
        logger.info("Navigating to {} module: {}", moduleName, url);
        driver.get(url);
    }
}
