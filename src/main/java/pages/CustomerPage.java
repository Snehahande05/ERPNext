package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the ERPNext Customer Module (/app/customer).
 */
public class CustomerPage extends BasePage {

    private final By pageTitle = By.cssSelector(".page-head .title-text");
    private final By listViewContainer = By.cssSelector(".frappe-list");

    public CustomerPage(WebDriver driver) {
        super(driver);
    }

    public void open(String baseUrl) {
        logger.info("Navigating to Customer module");
        driver.get(baseUrl + "/app/customer");
    }

    public boolean isCustomerModuleAccessible() {
        return getCurrentUrl().contains("/app/customer") &&
               (isDisplayed(pageTitle) || isDisplayed(listViewContainer));
    }

    public String getHeaderText() {
        return isDisplayed(pageTitle) ? waitForVisible(pageTitle).getText().trim() : "";
    }
}
