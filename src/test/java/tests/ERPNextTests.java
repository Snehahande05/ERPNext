package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;
import pages.CustomerPage;
import pages.DashboardPage;
import pages.ItemPage;
import pages.LoginPage;
import pages.SalesOrderPage;
import utilities.ConfigReader;

/**
 * Automated TestNG suite covering TC01 through TC06 for ERPNext Demo.
 */
public class ERPNextTests extends BaseTest {

    @Test(priority = 1, description = "TC01: Verify that the ERPNext login page loads successfully")
    public void TC01_verifyLoginPageLoads() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(baseUrl);

        Assert.assertTrue(loginPage.isLoginHeadingDisplayed(), "Login heading should be visible");
        Assert.assertTrue(loginPage.isEmailFieldDisplayed(), "Email field should be visible");
        Assert.assertTrue(loginPage.isPasswordFieldDisplayed(), "Password field should be visible");
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(), "Login button should be visible");
        logger.info("TC01 Assertion passed: Login page heading '{}'", loginPage.getLoginHeadingText());
    }

    @Test(priority = 2, description = "TC02: Verify successful login using valid demo credentials")
    public void TC02_verifyValidLogin() {
        String email = ConfigReader.getDemoEmail();
        String password = ConfigReader.getDemoPassword();
        if (email.isBlank() || password.isBlank()) {
            throw new SkipException("Demo credentials not provided in ERPNEXT_EMAIL / ERPNEXT_PASSWORD environment variables.");
        }

        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(baseUrl);
        loginPage.login(email, password);

        DashboardPage dashboardPage = new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isLoggedIn(), "User should be redirected to /app dashboard after valid login");
    }

    @Test(priority = 3, description = "TC03: Verify that invalid login credentials are rejected")
    public void TC03_verifyInvalidLoginRejected() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(baseUrl);
        loginPage.login("invalid_user@example.com", "WrongPassword123!");

        Assert.assertTrue(loginPage.isLoginRejected(), "Invalid login should be rejected and remain on /login");
        logger.info("TC03 Assertion passed: Invalid credentials were rejected");
    }

    @Test(priority = 4, description = "TC04: Verify accessibility of the Customer module")
    public void TC04_verifyCustomerModuleAccessibility() {
        loginIfCredentialsAvailable();
        CustomerPage customerPage = new CustomerPage(driver);
        customerPage.open(baseUrl);

        Assert.assertTrue(customerPage.isCustomerModuleAccessible(),
                "Customer module should be accessible at /app/customer");
    }

    @Test(priority = 5, description = "TC05: Verify accessibility of the Item module")
    public void TC05_verifyItemModuleAccessibility() {
        loginIfCredentialsAvailable();
        ItemPage itemPage = new ItemPage(driver);
        itemPage.open(baseUrl);

        Assert.assertTrue(itemPage.isItemModuleAccessible(),
                "Item module should be accessible at /app/item");
    }

    @Test(priority = 6, description = "TC06: Verify accessibility of the Sales Order module")
    public void TC06_verifySalesOrderModuleAccessibility() {
        loginIfCredentialsAvailable();
        SalesOrderPage salesOrderPage = new SalesOrderPage(driver);
        salesOrderPage.open(baseUrl);

        Assert.assertTrue(salesOrderPage.isSalesOrderModuleAccessible(),
                "Sales Order module should be accessible at /app/sales-order");
    }

    private void loginIfCredentialsAvailable() {
        String email = ConfigReader.getDemoEmail();
        String password = ConfigReader.getDemoPassword();
        if (email.isBlank() || password.isBlank()) {
            throw new SkipException("Requires authenticated session: ERPNEXT_EMAIL / ERPNEXT_PASSWORD not set.");
        }
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(baseUrl);
        loginPage.login(email, password);
        DashboardPage dashboardPage = new DashboardPage(driver);
        if (!dashboardPage.isLoggedIn()) {
            throw new SkipException("Login failed or session restricted on public demo.");
        }
    }
}
