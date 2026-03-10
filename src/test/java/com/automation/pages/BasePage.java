package com.automation.pages;

import com.microsoft.playwright.Page;

public class BasePage {
    protected Page page;

    public BasePage(Page page) {
        this.page = page;
    }

    protected void navigate(String url) {
        page.navigate(url);
    }

    protected void click(String selector) {
        page.click(selector);
    }

    protected void fill(String selector, String text) {
        page.fill(selector, text);
    }

    protected void type(String selector, String text) {
        page.type(selector, text);
    }

    protected String getText(String selector) {
        return page.textContent(selector);
    }

    protected void pressKey(String key) {
        page.press("body", key);
    }

    protected void waitForSelector(String selector) {
        page.waitForSelector(selector);
    }

    protected boolean isElementVisible(String selector) {
        try {
            return page.isVisible(selector);
        } catch (Exception e) {
            return false;
        }
    }

    protected Page getPage() {
        return page;
    }
}
