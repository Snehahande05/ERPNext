package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the ERPNext Item Module (/app/item).
 */
public class ItemPage extends BasePage {

    private final By pageTitle = By.cssSelector(".page-head .title-text");
    private final By listViewContainer = By.cssSelector(".frappe-list");

    public ItemPage(WebDriver driver) {
        super(driver);
    }

    public void open(String baseUrl) {
        logger.info("Navigating to Item module");
        driver.get(baseUrl + "/app/item");
    }

    public boolean isItemModuleAccessible() {
        return getCurrentUrl().contains("/app/item") &&
               (isDisplayed(pageTitle) || isDisplayed(listViewContainer));
    }

    public String getHeaderText() {
        return isDisplayed(pageTitle) ? waitForVisible(pageTitle).getText().trim() : "";
    }
}
