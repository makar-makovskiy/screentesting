package com.gohard.test;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * PNG в отчёт Allure и файлы в {@code target/screenshots/}.
 */
public final class AllureScreenshotHelper {

    private static final DateTimeFormatter STAMP =
            DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

    private AllureScreenshotHelper() {
    }

    @Step("Скриншот: {name}")
    public static void attachFullPage(WebDriver driver, String name) {
        byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        writeToTargetScreenshots(safeFilePart(name) + "-full", png);
        Allure.addAttachment(name, "image/png", new ByteArrayInputStream(png), "png");
    }

    @Step("Скриншот элемента: {name}")
    public static void attachElement(WebDriver driver, WebElement element, String name) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", element);
        byte[] png = element.getScreenshotAs(OutputType.BYTES);
        writeToTargetScreenshots(safeFilePart(name) + "-element", png);
        Allure.addAttachment(name, "image/png", new ByteArrayInputStream(png), "png");
    }

    private static String safeFilePart(String name) {
        return name.replaceAll("[^\\p{L}\\p{N}_-]+", "_");
    }

    private static void writeToTargetScreenshots(String baseName, byte[] png) {
        try {
            Path dir = Path.of("target", "screenshots");
            Files.createDirectories(dir);
            String file = STAMP.format(LocalDateTime.now()) + "_" + baseName + ".png";
            Files.write(dir.resolve(file), png);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
