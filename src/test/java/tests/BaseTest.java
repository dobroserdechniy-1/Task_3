package tests;

import client.UserApiClient;
import config.WebDriverConfig;
import io.qameta.allure.Step;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import pages.*;

public abstract class BaseTest {
    protected WebDriver driver;
    protected UserApiClient userApiClient;

    protected MainPage mainPage;
    protected LoginPage loginPage;
    protected RegisterPage registerPage;
    protected ForgotPasswordPage forgotPasswordPage;
    protected ProfilePage profilePage;

    @BeforeEach
    @Step("Setup test")
    public void setUp() {
        userApiClient = new UserApiClient();
        driver = WebDriverConfig.createDriver();
        initPages();
    }

    @AfterEach
    @Step("Cleanup test")
    public void tearDown() {
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception e) {
                System.err.println("Error closing driver: " + e.getMessage());
            }
            driver = null;
        }
    }

    @Step("Initialize page objects")
    protected void initPages() {
        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        registerPage = new RegisterPage(driver);
        forgotPasswordPage = new ForgotPasswordPage(driver);
        profilePage = new ProfilePage(driver);
    }
}