package com.example.framework.pages;

import com.microsoft.playwright.Page;

public class HomePage extends BasePage {
    private final String sampleButton = "button#sample";

    public HomePage(Page page) {
        super(page);
    }

    public void open(String url) {
        navigate(url);
    }

    public boolean isLoaded() {
        return page.locator("body").isVisible();
    }

    public void clickSampleButton() {
        click(sampleButton);
    }
}