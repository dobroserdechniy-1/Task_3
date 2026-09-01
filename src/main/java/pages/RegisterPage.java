package pages;

import config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class RegisterPage extends BasePage {

    private final By nameInput = By.xpath(".//label[contains(text(), 'Имя')]/following-sibling::input");
    private final By emailInput = By.xpath(".//label[contains(text(), 'Email')]/following-sibling::input");
    private final By passwordInput = By.xpath(".//label[contains(text(), 'Пароль')]/following-sibling::input");
    private final By registerButton = By.xpath(".//button[contains(text(), 'Зарегистрироваться')]");
    private final By loginLink = By.xpath(".//a[contains(text(), 'Войти')]");
    private final By passwordError = By.xpath(".//p[contains(text(), 'Некорректный пароль')]");
    private final By successMessage = By.xpath(".//h2[contains(text(), 'Вход')]");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public RegisterPage open() {
        driver.get(Config.URL_REGISTER_PAGE);
        return this;
    }

    public RegisterPage register(String name, String email, String password) {
        wait.until(ExpectedConditions.elementToBeClickable(nameInput)).sendKeys(name);
        wait.until(ExpectedConditions.elementToBeClickable(emailInput)).sendKeys(email);
        wait.until(ExpectedConditions.elementToBeClickable(passwordInput)).sendKeys(password);
        wait.until(ExpectedConditions.elementToBeClickable(registerButton)).click();
        return this;
    }

    public LoginPage clickLoginLink() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
        return new LoginPage(driver);
    }

    public boolean isRegistrationSuccessful() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isPasswordErrorDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(passwordError)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorMessageText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(passwordError)).getText();
    }
}