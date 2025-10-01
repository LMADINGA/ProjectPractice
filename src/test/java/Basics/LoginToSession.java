package Basics;

import pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class LoginToSession {

    WebDriver driver;
    LoginPage loginPage;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.ndosiautomation.co.za/"); // replace with actual URL
        loginPage = new LoginPage(driver);
    }

    @Test(priority = 1)
    public void validLogin_ShouldShowTabs_AndTokenExists() {
        loginPage.enterUsername("lwazitest@gmail.com");
        loginPage.enterPassword("lwazi2025");
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.isTabsVisible(), "Tabs should be visible");
        Assert.assertTrue(loginPage.isAuthTokenPresent(), "Auth token should exist in localStorage");
    }

    @Test(priority = 2)
    public void invalidPassword_ShouldShowAlert() {
        loginPage.enterUsername("lwazitest@gmail.com");
        loginPage.enterPassword("pss34");
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.getAlertMessage().contains("Invalid credentials"),
                "Alert should show invalid credentials");
    }

    @Test(priority = 3)
    public void extraSpaces_ShouldStillLogin() {
        loginPage.enterUsername("  testuser  ");
        loginPage.enterPassword("  password123  ");
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.isTabsVisible(), "Login should succeed even with spaces");
    }

    @Test(priority = 4)
    public void switchTabAndBack_ShouldForceLogout() {
        driver.switchTo().newWindow(org.openqa.selenium.WindowType.TAB);
        driver.get("https://www.ndosiautomation.co.za/");
        driver.close();

        driver.switchTo().window(driver.getWindowHandles().iterator().next());
        driver.navigate().refresh();

        Assert.assertFalse(loginPage.isAuthTokenPresent(), "Auth token should be removed");
    }

    @Test(priority = 5)
    public void clickLogout_ShouldRemoveToken_AndShowLoginScreen() {
        loginPage.enterUsername("lwazitest@gmail.com");
        loginPage.enterPassword("lwazi2025");
        loginPage.clickLogin();

        loginPage.clickLogout();

        Assert.assertFalse(loginPage.isAuthTokenPresent(), "Auth token should be removed");
        Assert.assertTrue(driver.getCurrentUrl().contains("login"), "Should be redirected to login page");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
