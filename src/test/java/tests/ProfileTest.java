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
public class ProfileTest extends BaseTest {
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
    @DisplayName("Navigate to profile via personal account")
    public void navigateToProfile() {
        mainPage.open()
                .clickLoginButton()
                .login(testUser.getEmail(), testUser.getPassword());

        profilePage = mainPage.clickPersonalAccount();
        assertTrue(profilePage.isProfilePageDisplayed());
    }

    @Test
    @DisplayName("Navigate to constructor from profile")
    public void navigateToConstructorFromProfile() {
        mainPage.open()
                .clickLoginButton()
                .login(testUser.getEmail(), testUser.getPassword());

        profilePage = mainPage.clickPersonalAccount();
        assertTrue(profilePage.isProfilePageDisplayed());

        mainPage = profilePage.clickConstructor();
        assertTrue(mainPage.isMainPageLoaded());
    }

    @Test
    @DisplayName("Navigate to constructor via logo from profile")
    public void navigateToConstructorViaLogo() {
        mainPage.open()
                .clickLoginButton()
                .login(testUser.getEmail(), testUser.getPassword());

        profilePage = mainPage.clickPersonalAccount();
        assertTrue(profilePage.isProfilePageDisplayed());

        mainPage = profilePage.clickLogo();
        assertTrue(mainPage.isMainPageLoaded());
    }

    @Test
    @DisplayName("Logout from profile")
    public void logoutFromProfile() {
        mainPage.open()
                .clickLoginButton()
                .login(testUser.getEmail(), testUser.getPassword());

        profilePage = mainPage.clickPersonalAccount();
        assertTrue(profilePage.isProfilePageDisplayed());

        profilePage.clickLogout();
        assertTrue(profilePage.isUserLoggedOut());
    }
}