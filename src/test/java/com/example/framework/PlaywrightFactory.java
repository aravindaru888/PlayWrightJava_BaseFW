package com.example.framework;

import com.example.framework.utils.ConfigReader;
import com.microsoft.playwright.*;
import java.util.HashMap;
import java.util.Map;

public class PlaywrightFactory {
    private static final ThreadLocal<Playwright> PLAYWRIGHT = new ThreadLocal<>();
    private static final ThreadLocal<Browser> BROWSER = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> CONTEXT = new ThreadLocal<>();
    private static final ThreadLocal<Page> PAGE = new ThreadLocal<>();

    public static void initBrowser() {
        if (PLAYWRIGHT.get() != null) {
            return;
        }
        Playwright pw = Playwright.create();
        PLAYWRIGHT.set(pw);

        String browserName = ConfigReader.getOrDefault("browser", "chromium");
        boolean headless = ConfigReader.getBoolean("headless", true);

        BrowserType browserType = getBrowserType(pw, browserName);
        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions().setHeadless(headless);

        // Optional: pass proxy or other launch options from config
        BROWSER.set(browserType.launch(options));

        Browser.NewContextOptions ctxOptions = new Browser.NewContextOptions();
        // Set viewport or other options via config if needed
        CONTEXT.set(BROWSER.get().newContext(ctxOptions));
        PAGE.set(CONTEXT.get().newPage());
    }

    private static BrowserType getBrowserType(Playwright pw, String browserName) {
        switch (browserName.toLowerCase()) {
            case "firefox":
                return pw.firefox();
            case "webkit":
                return pw.webkit();
            default:
                return pw.chromium();
        }
    }

    public static Page page() {
        return PAGE.get();
    }

    public static Browser browser() {
        return BROWSER.get();
    }

    public static void cleanup() {
        try {
            if (PAGE.get() != null) {
                PAGE.get().close();
            }
            if (CONTEXT.get() != null) {
                CONTEXT.get().close();
            }
            if (BROWSER.get() != null) {
                BROWSER.get().close();
            }
            if (PLAYWRIGHT.get() != null) {
                PLAYWRIGHT.get().close();
            }
        } finally {
            PAGE.remove();
            CONTEXT.remove();
            BROWSER.remove();
            PLAYWRIGHT.remove();
        }
    }
}