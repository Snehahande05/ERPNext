package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for ERPNext Business Reports (/app/query-report/Accounts%20Receivable).
 */
public class ReportsPage extends BasePage {

    private final By pageTitle = By.cssSelector(".page-head .title-text");
    private final By reportContainer = By.cssSelector(".report-wrapper, .datatable, .frappe-list");

    public ReportsPage(WebDriver driver) {
        super(driver);
    }

    public void open(String baseUrl) {
        logger.info("Navigating to ERPNext Reports module");
        driver.get(baseUrl + "/app/query-report/Accounts%20Receivable");
    }

    public boolean isReportsModuleAccessible() {
        return getCurrentUrl().contains("/app/query-report") &&
               (isDisplayed(pageTitle) || isDisplayed(reportContainer));
    }

    public String getHeaderText() {
        return isDisplayed(pageTitle) ? waitForVisible(pageTitle).getText().trim() : "";
    }
}
