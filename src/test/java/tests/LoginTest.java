package tests;

import io.qameta.allure.junit5.AllureJunit5;
import model.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import utils.DataGenerator;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(AllureJunit5.class)
public class LoginTest extends BaseTest {
    private User testUser;
    private String accessToken;

    @Override
    @BeforeEach
    public void setUp() {
        super.setUp();
        testUser = DataGenerator.generateRandomUser();
        accessToken = userApiClient.createAndGetToken(testUser);
    }

    @Override
    @AfterEach
    public void tearDown() {
        if (accessToken != null) {
            userApiClient.deleteUser(accessToken);
        }
        super.tearDown();
    }

    @Test
    @DisplayName("Login via main page button")
    public void loginViaMainPageButton() {
        mainPage.open()
                .clickLoginButton()
                .login(testUser.getEmail(), testUser.getPassword());

        assertTrue(mainPage.isMainPageLoaded());
        assertTrue(mainPage.isUserLoggedIn());
    }

    @Test
    @DisplayName("Login via personal account button")
    public void loginViaPersonalAccount() {
        mainPage.open();
        loginPage = mainPage.clickPersonalAccountToLogin();

        assertTrue(loginPage.isLoginPageDisplayed());
        loginPage.login(testUser.getEmail(), testUser.getPassword());

        assertTrue(mainPage.isMainPageLoaded());
        assertTrue(mainPage.isUserLoggedIn());
    }

    @Test
    @DisplayName("Login via registration page")
    public void loginViaRegistrationPage() {
        registerPage.open()
                .clickLoginLink()
                .login(testUser.getEmail(), testUser.getPassword());

        assertTrue(mainPage.isMainPageLoaded());
        assertTrue(mainPage.isUserLoggedIn());
    }

    @Test
    @DisplayName("Login via forgot password page")
    public void loginViaForgotPasswordPage() {
        forgotPasswordPage.open()
                .clickLoginLink()
                .login(testUser.getEmail(), testUser.getPassword());

        assertTrue(mainPage.isMainPageLoaded());
        assertTrue(mainPage.isUserLoggedIn());
    }
}