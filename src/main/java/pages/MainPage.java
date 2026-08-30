package pages;

import config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MainPage extends BasePage {

    private final By loginButton = By.xpath(".//button[contains(text(), 'Войти в аккаунт')]");
    private final By personalAccount = By.xpath(".//p[contains(text(), 'Личный Кабинет')]");
    private final By bunsTab = By.xpath(".//span[contains(text(), 'Булки')]/parent::div");
    private final By saucesTab = By.xpath(".//span[contains(text(), 'Соусы')]/parent::div");
    private final By fillingsTab = By.xpath(".//span[contains(text(), 'Начинки')]/parent::div");
    private final By activeTab = By.xpath(".//div[contains(@class, 'tab_tab_type_current')]");
    private final By constructorHeader = By.xpath(".//h1[contains(text(), 'Соберите бургер')]");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    public MainPage open() {
        driver.get(Config.BASE_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(constructorHeader));
        return this;
    }

    public LoginPage clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        return new LoginPage(driver);
    }

    public ProfilePage clickPersonalAccount() {
        wait.until(ExpectedConditions.elementToBeClickable(personalAccount)).click();
        return new ProfilePage(driver);
    }

    public LoginPage clickPersonalAccountToLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(personalAccount)).click();
        return new LoginPage(driver);
    }

    public MainPage clickBunsTab() {
        wait.until(ExpectedConditions.elementToBeClickable(bunsTab)).click();
        return this;
    }

    public MainPage clickSaucesTab() {
        wait.until(ExpectedConditions.elementToBeClickable(saucesTab)).click();
        return this;
    }

    public MainPage clickFillingsTab() {
        wait.until(ExpectedConditions.elementToBeClickable(fillingsTab)).click();
        return this;
    }

    public boolean isBunsTabActive() {
        try {
            String activeTabText = wait.until(ExpectedConditions.visibilityOfElementLocated(activeTab))
                    .getText();
            return activeTabText.contains("Булки");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isSaucesTabActive() {
        try {
            String activeTabText = wait.until(ExpectedConditions.visibilityOfElementLocated(activeTab))
                    .getText();
            return activeTabText.contains("Соусы");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isFillingsTabActive() {
        try {
            String activeTabText = wait.until(ExpectedConditions.visibilityOfElementLocated(activeTab))
                    .getText();
            return activeTabText.contains("Начинки");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isMainPageLoaded() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(constructorHeader)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isUserLoggedIn() {
        try {
            return wait.until(ExpectedConditions.invisibilityOfElementLocated(loginButton));
        } catch (Exception e) {
            return false;
        }
    }
}