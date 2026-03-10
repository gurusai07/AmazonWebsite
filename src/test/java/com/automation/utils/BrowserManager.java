package com.automation.utils;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BrowserManager {
    private static final ThreadLocal<Playwright> playwrightThreadLocal = new ThreadLocal<>();
    private static final ThreadLocal<Browser> browserThreadLocal = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> contextThreadLocal = new ThreadLocal<>();
    private static final ThreadLocal<Page> pageThreadLocal = new ThreadLocal<>();

    private static final String BROWSER_TYPE = System.getProperty("browser", "chromium");
    private static final boolean HEADLESS = Boolean.parseBoolean(System.getProperty("headless", "false"));

    /**
     * Initialize browser and get Page instance
     */
    public static Page getPage() {
        if (pageThreadLocal.get() == null) {
            initializeBrowser();
        }
        return pageThreadLocal.get();
    }

    /**
     * Initialize Playwright and Browser
     */
    private static void initializeBrowser() {
        Playwright playwright = Playwright.create();
        playwrightThreadLocal.set(playwright);

        Browser browser = getBrowser(playwright);
        browserThreadLocal.set(browser);

        BrowserContext context = browser.newContext();
        contextThreadLocal.set(context);

        Page page = context.newPage();
        pageThreadLocal.set(page);
    }

    /**
     * Get browser based on type
     */
    private static Browser getBrowser(Playwright playwright) {
        switch (BROWSER_TYPE.toLowerCase()) {
            case "firefox":
                return playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(HEADLESS));
            case "webkit":
                return playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(HEADLESS));
            default:
                return playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(HEADLESS));
        }
    }

    /**
     * Close browser and cleanup
     */
    public static void closeBrowser() {
        Page page = pageThreadLocal.get();
        if (page != null) {
            page.close();
            pageThreadLocal.remove();
        }

        BrowserContext context = contextThreadLocal.get();
        if (context != null) {
            context.close();
            contextThreadLocal.remove();
        }

        Browser browser = browserThreadLocal.get();
        if (browser != null) {
            browser.close();
            browserThreadLocal.remove();
        }

        Playwright playwright = playwrightThreadLocal.get();
        if (playwright != null) {
            playwright.close();
            playwrightThreadLocal.remove();
        }
    }

    /**
     * Get current browser instance
     */
    public static Browser getBrowser() {
        return browserThreadLocal.get();
    }

    /**
     * Get current context instance
     */
    public static BrowserContext getContext() {
        return contextThreadLocal.get();
    }
}
