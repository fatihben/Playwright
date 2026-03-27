import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.sun.source.tree.AssertTree;

import java.awt.*;

public class P04_PAgeMetodlari {
    public static void main(String[] args) {
        Dimension screenSize=Toolkit.getDefaultToolkit().getScreenSize();
        int widht=screenSize.width;
        int height=screenSize.height;
        Playwright playwright=Playwright.create();
        Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(50));
        Page page= browser.newPage();
        page.navigate("https://www.testotomasyonu.com");
        //page.fill("(//*[text()='Global Search'])[1]","iphone");

        page.type("(//*[text()='Global Search'])[1]","iphone");
        page.locator("(//*[text()='Search'])[1]").press("Enter");
        System.out.println(page.title());
page.hover("//img[@class='lazy']");
        System.out.println(page.isVisible("//a[@class='quickviewtext']"));
        page.close();
        browser.close();
        playwright.close();
    }
}
