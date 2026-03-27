import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import java.awt.*;

public class P13_Actions {
    public static void main(String[] args) throws InterruptedException {
        Playwright playwright=Playwright.create();
        Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page=browser.newPage();

        Dimension setScreen=Toolkit.getDefaultToolkit().getScreenSize();
        int width=setScreen.width;
        int height=setScreen.height;
        page.setViewportSize(width,height);
        page.navigate("https://ebay.com");
        page.getByPlaceholder("Search for anything").fill("bicycle");
        page.keyboard().press("Enter");
        page.goBack();

        page.getByText("register").first().click();
        Thread.sleep(4000);
    }
}
