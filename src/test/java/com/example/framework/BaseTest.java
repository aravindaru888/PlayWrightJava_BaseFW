package com.example.framework;

import com.example.framework.utils.ConfigReader;
import org.testng.annotations.*;
import com.microsoft.playwright.Page;

public class BaseTest {

    @BeforeMethod(alwaysRun = true)
    @Parameters({"baseUrl"})
    public void setup(@Optional String baseUrl) {
        PlaywrightFactory.initBrowser();
        // You can navigate here or in the tests
        String url = baseUrl == null ? ConfigReader.getOrDefault("baseUrl", "https://example.com") : baseUrl;
        Page page = PlaywrightFactory.page();
        page.navigate(url);
    }

    protected Page page() {
        return PlaywrightFactory.page();
    }

    @AfterMethod(alwaysRun = true)
    public void teardown() {
       // PlaywrightFactory.cleanup();
    }
}