package Practice;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Page;

public class AmazonLaunch {

    public static void main(String[] args) {
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        BrowserContext browserContext = browser.newContext();
        Page page = browserContext.newPage();
        page.navigate("https://www.amazon.in/");
        page.click("//input[@placeholder='Search Amazon.in']");
        page.fill("//input[@placeholder='Search Amazon.in']", "iPhone 14  Pro Max");
        page.click("//div[@class='nav-right']//input");

        System.out.println("Amazon Launch");
    }

}
