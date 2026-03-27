import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import java.awt.*;
import java.util.List;

public class P17_MultipleWindow {
    public static void main(String[] args) {
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();

        Dimension setScreen = Toolkit.getDefaultToolkit().getScreenSize();
        int width = setScreen.width;
        int height = setScreen.height;
        page.setViewportSize(width, height);
        page.navigate("https://demoqa.com/browser-windows");

        Page popup=page.waitForPopup(new Page.WaitForPopupOptions().setPredicate(
                p-> p.context().pages().size()==2),()->{page.getByText("New Window").first().click();});
        List<Page> pages=popup.context().pages();
        System.out.println(pages.size());

    }
}
