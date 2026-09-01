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
public class RegistrationTest extends BaseTest {
    private String accessToken;
    private User testUser;

    @Override
    @BeforeEach
    public void setUp() {
        super.setUp();
        testUser = DataGenerator.generateRandomUser();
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
    @DisplayName("Successful registration")
    public void successfulRegistration() {
        registerPage.open()
                .register(testUser.getName(), testUser.getEmail(), testUser.getPassword());

        assertTrue(registerPage.isRegistrationSuccessful());
        accessToken = userApiClient.createAndGetToken(testUser);
    }

    @Test
    @DisplayName("Registration with invalid password - should show error")
    public void registrationWithInvalidPassword() {
        String invalidPassword = DataGenerator.generateInvalidPassword();

        registerPage.open()
                .register(DataGenerator.generateName(), DataGenerator.generateEmail(), invalidPassword);

        assertTrue(registerPage.isPasswordErrorDisplayed());
        assertTrue(registerPage.getErrorMessageText().contains("Некорректный пароль"));
    }
}