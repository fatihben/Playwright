import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import java.awt.*;

public class P03_PageMetodlari {
    public static void main(String[] args) throws InterruptedException {
        Dimension screenSize=Toolkit.getDefaultToolkit().getScreenSize();
        int widht=screenSize.width;
        int height=screenSize.height;
        Playwright playwright=Playwright.create();
        Browser browser=playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page= browser.newPage();
        page.navigate("https://www.babayigit.net/test");
        page.setViewportSize(widht,height);
        Thread.sleep(5000);
        System.out.println(page.title());
        page.navigate("https://www.testotomasyonu.com");

        page.goBack();
        Thread.sleep(5000);
        System.out.println(page.title());

        page.reload();
        Thread.sleep(5000);
        System.out.println(page.title());
        page.goForward();
        System.out.println(page.title());

        page.goBack();
        page.click("//a[normalize-space()='Login']");
        System.out.println(page.title());
////a[normalize-space()='Login']
        page.close();
        browser.close();
        playwright.close();
    }
}
