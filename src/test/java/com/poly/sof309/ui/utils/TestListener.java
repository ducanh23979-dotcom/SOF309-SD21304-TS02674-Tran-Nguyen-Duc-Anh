package com.poly.sof309.ui.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

/**
 * [Y4 - Tuần 4] TestNG Listener tự động chụp ảnh màn hình lưu vào screenshots/ khi test thất bại.
 */
public class TestListener implements ITestListener {

    private static final Path SCREENSHOT_DIR = Path.of("screenshots");

    @Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver = DriverManager.getDriver();
        if (!(driver instanceof TakesScreenshot)) {
            return;
        }
        try {
            Files.createDirectories(SCREENSHOT_DIR);
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String fileName = result.getName() + "_" + System.currentTimeMillis() + ".png";
            Path dest = SCREENSHOT_DIR.resolve(fileName);
            Files.copy(src.toPath(), dest, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("[TestListener] Da chup anh loi tai: " + dest.toAbsolutePath());
        } catch (IOException e) {
            System.err.println("[TestListener] Khong the luu anh chup man hinh: " + e.getMessage());
        }
    }
}
