import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import java.awt.*;

public class P13a_RadioButton {
    public static void main(String[] args) throws InterruptedException {
        Playwright playwright=Playwright.create();
        Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page=browser.newPage();

        Dimension setScreen=Toolkit.getDefaultToolkit().getScreenSize();
        int width=setScreen.width;
        int height=setScreen.height;
        page.setViewportSize(width,height);
        page.navigate("https://demoqa.com/radio-button");
        page.locator(".form-check-label").first().check();
        Thread.sleep(1000);
        System.out.println(page.locator(".form-check-label").first().isChecked());

    }
}
