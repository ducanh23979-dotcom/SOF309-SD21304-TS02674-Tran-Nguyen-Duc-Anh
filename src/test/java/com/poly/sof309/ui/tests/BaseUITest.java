package com.poly.sof309.ui.tests;

import com.poly.sof309.ui.utils.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * [Y4 - Tuần 4] Lớp test cơ sở cho các kịch bản Selenium TestNG chạy độc lập từng method.
 */
public abstract class BaseUITest {

    protected final String baseUrl = System.getProperty("baseUrl", "http://localhost:8080/FOODGO");

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverManager.initDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }

    protected WebDriver getDriver() {
        return DriverManager.getDriver();
    }
}
