package com.poly.sof309.ui.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

/**
 * [Y4 - Tuần 4] Quản lý WebDriver theo ThreadLocal để hỗ trợ TestListener chụp ảnh khi fail
 * và hỗ trợ cả chế độ có giao diện (Local) lẫn Headless (CI/CD).
 */
public final class DriverManager {

    private static final ThreadLocal<WebDriver> DRIVER_THREAD_LOCAL = new ThreadLocal<>();

    private DriverManager() {
    }

    public static WebDriver initDriver() {
        ChromeOptions options = new ChromeOptions();
        boolean isCi = Boolean.parseBoolean(System.getenv("CI"));
        boolean isHeadlessProp = Boolean.parseBoolean(System.getProperty("headless", "false"));

        if (isCi || isHeadlessProp) {
            options.addArguments("--headless=new");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--window-size=1920,1080");
        }

        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        if (!isCi && !isHeadlessProp) {
            driver.manage().window().maximize();
        }
        DRIVER_THREAD_LOCAL.set(driver);
        return driver;
    }

    public static WebDriver getDriver() {
        return DRIVER_THREAD_LOCAL.get();
    }

    public static void quitDriver() {
        WebDriver driver = DRIVER_THREAD_LOCAL.get();
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                DRIVER_THREAD_LOCAL.remove();
            }
        }
    }
}
