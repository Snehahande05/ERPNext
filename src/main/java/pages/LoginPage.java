package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the ERPNext / Frappe Login Page.
 */
public class LoginPage extends BasePage {

    private final By loginHeading = By.cssSelector(".for-login h4");
    private final By emailField = By.id("login_email");
    private final By passwordField = By.id("login_password");
    private final By loginButton = By.cssSelector("button.btn-login");
    private final By errorMessage = By.cssSelector(".alert-danger");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void open(String baseUrl) {
        String url = baseUrl + "/login";
        logger.info("Navigating to ERPNext Login Page: {}", url);
        driver.get(url);
    }

    public boolean isLoginHeadingDisplayed() {
        return isDisplayed(loginHeading);
    }

    public String getLoginHeadingText() {
        return waitForVisible(loginHeading).getText().trim();
    }

    public boolean isEmailFieldDisplayed() {
        return isDisplayed(emailField);
    }

    public boolean isPasswordFieldDisplayed() {
        return isDisplayed(passwordField);
    }

    public boolean isLoginButtonDisplayed() {
        return isDisplayed(loginButton);
    }

    public void enterEmail(String email) {
        type(emailField, email, "Email Field", false);
    }

    public void enterPassword(String password) {
        type(passwordField, password, "Password Field", true);
    }

    public void clickLogin() {
        click(loginButton, "Login Button");
    }

    public void login(String email, String password) {
        logger.info("Attempting login for user: {}", email);
        enterEmail(email);
        enterPassword(password);
        clickLogin();
    }

    public boolean isLoginRejected() {
        // Wait for Frappe's genuine rejected-login message:
        // button text updates to "Invalid Login. Try again." or .alert-danger displays an error message.
        try {
            return wait.until(d -> {
                String btnText = d.findElement(loginButton).getText().toLowerCase();
                boolean hasInvalidBtnText = btnText.contains("invalid") || btnText.contains("try again");
                boolean hasAlertError = !d.findElements(errorMessage).isEmpty()
                        && d.findElement(errorMessage).isDisplayed()
                        && !d.findElement(errorMessage).getText().isBlank();
                if (hasInvalidBtnText || hasAlertError) {
                    logger.info("Genuine login rejection verified; button text: '{}'", d.findElement(loginButton).getText());
                    return true;
                }
                return false;
            });
        } catch (Exception e) {
            logger.warn("No genuine login rejection message observed within timeout");
            return false;
        }
    }
}
