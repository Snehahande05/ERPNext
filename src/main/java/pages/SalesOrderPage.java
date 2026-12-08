package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the ERPNext Sales Order Module (/app/sales-order).
 */
public class SalesOrderPage extends BasePage {

    private final By pageTitle = By.cssSelector(".page-head .title-text");
    private final By listViewContainer = By.cssSelector(".frappe-list");

    public SalesOrderPage(WebDriver driver) {
        super(driver);
    }

    public void open(String baseUrl) {
        logger.info("Navigating to Sales Order module");
        driver.get(baseUrl + "/app/sales-order");
    }

    public boolean isSalesOrderModuleAccessible() {
        return getCurrentUrl().contains("/app/sales-order") &&
               (isDisplayed(pageTitle) || isDisplayed(listViewContainer));
    }

    public String getHeaderText() {
        return isDisplayed(pageTitle) ? waitForVisible(pageTitle).getText().trim() : "";
    }
}
