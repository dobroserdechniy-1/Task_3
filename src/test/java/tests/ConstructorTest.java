package tests;

import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(AllureJunit5.class)
public class ConstructorTest extends BaseTest {

    @Test
    @DisplayName("Switch to buns tab")
    public void switchToBunsTab() {
        mainPage.open();
        assertTrue(mainPage.isBunsTabActive(), "Buns tab should be active");
    }

    @Test
    @DisplayName("Switch to sauces tab")
    public void switchToSaucesTab() {
        mainPage.open();
        mainPage.clickSaucesTab();
        assertTrue(mainPage.isSaucesTabActive(), "Sauces tab should be active");
    }

    @Test
    @DisplayName("Switch to fillings tab")
    public void switchToFillingsTab() {
        mainPage.open();
        mainPage.clickFillingsTab();
        assertTrue(mainPage.isFillingsTabActive(), "Fillings tab should be active");
    }
}