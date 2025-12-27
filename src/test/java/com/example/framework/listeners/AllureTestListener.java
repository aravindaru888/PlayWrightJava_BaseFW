package com.example.framework.listeners;

import com.example.framework.PlaywrightFactory;
import com.microsoft.playwright.Page;
import io.qameta.allure.Allure;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;

public class AllureTestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        try {
            Page page = PlaywrightFactory.page();
            if (page != null) {
                byte[] screenshot = page.screenshot(new Page.ScreenshotOptions().setFullPage(true));
                Allure.addAttachment("Screenshot - " + result.getName(), new ByteArrayInputStream(screenshot));
                // Optionally attach page source
                String html = page.content();
                Allure.addAttachment("Page source - " + result.getName(),
                        "text/html", html, ".html");
            }
        } catch (Exception e) {
            // swallow to not break test flow
            e.printStackTrace();
        }
    }

    @Override public void onTestStart(ITestResult result) {}
    @Override public void onTestSuccess(ITestResult result) {}
    @Override public void onTestSkipped(ITestResult result) {}
    @Override public void onTestFailedButWithinSuccessPercentage(ITestResult result) {}
    @Override public void onStart(ITestContext context) {}
    @Override public void onFinish(ITestContext context) {}
}