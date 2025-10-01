package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // ---- UPDATE THESE LOCATORS to match your application ----
    private final By usernameField = By.id("login-email");
    private final By passwordField = By.id("login-password");
    private final By loginButton   = By.id("login-submit");
    private final By logoutButton  = By.id("logout-btn");
    private final By alertBox      = By.id("alert");
    private final By tabsSection   = By.id("tabs");
    // --------------------------------------------------------

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open(String url) {
        driver.get(url);
    }

    public void enterUsername(String username) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));
        el.clear();
        el.sendKeys(username);
    }

    public void enterPassword(String password) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
        el.clear();
        el.sendKeys(password);
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public void clickLogout() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
        // wait for login button or login page to appear
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginButton));
    }

    public String getAlertText() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(alertBox)).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean areTabsVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(tabsSection)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isAuthTokenPresent() {
        Object token = ((JavascriptExecutor) driver)
                .executeScript("return window.localStorage.getItem('authToken');");
        return token != null && !token.toString().isEmpty();
    }

    public void removeAuthToken() {
        ((JavascriptExecutor) driver).executeScript("window.localStorage.removeItem('authToken');");
    }
}
