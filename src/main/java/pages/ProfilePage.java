package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProfilePage extends BasePage {

    private final By profileNav = By.xpath(".//nav[contains(@class, 'Account_nav')]");
    private final By logoutButton = By.xpath(".//button[contains(text(), 'Выход')]");
    private final By constructorLink = By.xpath(".//p[contains(text(), 'Конструктор')]");
    private final By logo = By.xpath(".//div[contains(@class, 'AppHeader_header__logo')]/a");
    private final By loginPageTitle = By.xpath(".//h2[contains(text(), 'Вход')]");

    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    public boolean isProfilePageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(profileNav)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public MainPage clickConstructor() {
        wait.until(ExpectedConditions.elementToBeClickable(constructorLink)).click();
        return new MainPage(driver);
    }

    public MainPage clickLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(logo)).click();
        return new MainPage(driver);
    }

    public ProfilePage clickLogout() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
        return this;
    }

    public boolean isUserLoggedOut() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(loginPageTitle)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}