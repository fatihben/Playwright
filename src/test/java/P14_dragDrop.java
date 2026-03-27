import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import java.awt.*;

public class P14_dragDrop {
    public static void main(String[] args) {
        Playwright playwright=Playwright.create();
        Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page=browser.newPage();

        Dimension setScreen=Toolkit.getDefaultToolkit().getScreenSize();
        int width=setScreen.width;
        int height=setScreen.height;
        page.setViewportSize(width,height);
        page.navigate("https://the-internet.herokuapp.com/drag_and_drop");
        page.locator(".column-a").dragTo(page.locator(".column-b"));

    }
}
