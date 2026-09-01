package pages;

import config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    private final By emailInput = By.xpath(".//input[@type='text' and @name='name']");
    private final By passwordInput = By.xpath(".//input[@type='password']");
    private final By loginButton = By.xpath(".//button[contains(text(), 'Войти')]");
    private final By loginPageTitle = By.xpath(".//h2[contains(text(), 'Вход')]");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public MainPage login(String email, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginPageTitle));

        WebElement emailElement = wait.until(ExpectedConditions.elementToBeClickable(emailInput));
        emailElement.clear();
        emailElement.sendKeys(email);

        WebElement passwordElement = wait.until(ExpectedConditions.elementToBeClickable(passwordInput));
        passwordElement.clear();
        passwordElement.sendKeys(password);

        WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        loginBtn.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//h1[contains(text(), 'Соберите бургер')]")));

        return new MainPage(driver);
    }


    public boolean isLoginPageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(loginPageTitle)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}