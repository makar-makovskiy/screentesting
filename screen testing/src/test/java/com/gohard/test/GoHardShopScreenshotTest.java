package com.gohard.test;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Скриншотное тестирование ключевых зон витрины {@link GoHardShopBaseTest#BASE_URL}.
 * <p>
 * Ключевые элементы для регрессии по визуалу: шапка, основной контент с товарами, подвал.
 */
@Epic("Витрина GO HARD Shop")
@Feature("Скриншоты UI")
class GoHardShopScreenshotTest extends GoHardShopBaseTest {

    @Test
    @DisplayName("Главная страница — полный экран")
    @Story("Главная")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Загрузка главной и полноэкранный скриншот для фиксации общего вида витрины.")
    void homePage_fullScreenScreenshot() {
        driver.get(BASE_URL);
        new WebDriverWait(driver, Duration.ofSeconds(20))
                .until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));
        AllureScreenshotHelper.attachFullPage(driver, "Главная — полный экран");
        assertTrue(driver.getTitle().toLowerCase().contains("go hard")
                || driver.getTitle().contains("GO HARD"), "Ожидался заголовок страницы магазина");
    }

    @Test
    @DisplayName("Шапка сайта — скриншот области навигации")
    @Story("Навигация")
    @Severity(SeverityLevel.NORMAL)
    @Description("Фиксируем верхнюю панель (логотип, меню) для визуального контроля.")
    void header_areaScreenshot() {
        driver.get(BASE_URL);
        WebElement header = findHeaderOrFallback();
        assertTrue(header.isDisplayed(), "Шапка должна быть видна");
        AllureScreenshotHelper.attachElement(driver, header, "Шапка — элемент");
        AllureScreenshotHelper.attachFullPage(driver, "Шапка — контекст страницы");
    }

    @Test
    @DisplayName("Блок товаров — фрагмент витрины")
    @Story("Каталог")
    @Severity(SeverityLevel.NORMAL)
    @Description("Скриншот области с карточками товаров (или основного контента, если разметка иная).")
    void productRegion_screenshot() {
        driver.get(BASE_URL);
        WebElement main = findMainContent();
        assertTrue(main.isDisplayed(), "Основной контент должен быть виден");
        AllureScreenshotHelper.attachElement(driver, main, "Основная зона витрины");
    }

    @Test
    @DisplayName("Подвал — скриншот нижней части страницы")
    @Story("Подвал")
    @Severity(SeverityLevel.MINOR)
    @Description("Нижняя часть страницы для проверки контактов, ссылок, копирайта.")
    void footer_areaScreenshot() {
        driver.get(BASE_URL);
        WebElement footer = findFooterOrFallback();
        assertTrue(footer.isDisplayed(), "Подвал должен быть виден");
        AllureScreenshotHelper.attachElement(driver, footer, "Подвал");
    }

    /**
     * Устойчивый поиск шапки: semantic header или первая строка навигации.
     */
    private WebElement findHeaderOrFallback() {
        List<By> candidates = List.of(
                By.cssSelector("header"),
                By.cssSelector("[role='banner']"),
                By.cssSelector("nav"),
                By.cssSelector(".header"),
                By.cssSelector("#header")
        );
        for (By locator : candidates) {
            List<WebElement> found = driver.findElements(locator);
            if (!found.isEmpty() && found.get(0).isDisplayed()) {
                return found.get(0);
            }
        }
        return driver.findElement(By.tagName("body"));
    }

    private WebElement findMainContent() {
        List<By> candidates = List.of(
                By.cssSelector("main"),
                By.cssSelector("[role='main']"),
                By.cssSelector(".products"),
                By.cssSelector("#products"),
                By.cssSelector(".catalog"),
                By.cssSelector(".shop")
        );
        for (By locator : candidates) {
            List<WebElement> found = driver.findElements(locator);
            if (!found.isEmpty() && found.get(0).isDisplayed()) {
                return found.get(0);
            }
        }
        return driver.findElement(By.tagName("body"));
    }

    private WebElement findFooterOrFallback() {
        List<By> candidates = List.of(
                By.cssSelector("footer"),
                By.cssSelector("[role='contentinfo']"),
                By.cssSelector(".footer"),
                By.cssSelector("#footer")
        );
        for (By locator : candidates) {
            List<WebElement> found = driver.findElements(locator);
            if (!found.isEmpty() && found.get(0).isDisplayed()) {
                return found.get(0);
            }
        }
        WebElement body = driver.findElement(By.tagName("body"));
        int h = body.getRect().getHeight();
        if (h > 400) {
            driver.executeScript("window.scrollTo(0, arguments[0])", Math.max(0, h - 400));
        }
        return body;
    }
}
