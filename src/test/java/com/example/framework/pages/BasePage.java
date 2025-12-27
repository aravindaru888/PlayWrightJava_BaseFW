package com.example.framework.pages;

import com.microsoft.playwright.Page;

public class BasePage {
    protected final Page page;

    public BasePage(Page page) {
        this.page = page;
    }

    public String getTitle() {
        return page.title();
    }

    public void navigate(String url) {
        page.navigate(url);
    }

    // common helpers
    protected void click(String selector) {
        page.click(selector);
    }

    protected void type(String selector, String text) {
        page.fill(selector, text);
    }
}