import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import java.awt.*;

public class P06_PageSelect {
    public static void main(String[] args) {
        Dimension screenSize=Toolkit.getDefaultToolkit().getScreenSize();
        int widht=screenSize.width;
        int height=screenSize.height;
        Playwright playwright=Playwright.create();
        Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(50));
        Page page= browser.newPage();
        page.setViewportSize(widht,height);
        page.navigate("https://testautomationpractice.blogspot.com");
        page.selectOption("(//*[@id=\"country\"])[1]","uk");
        System.out.println(page.textContent("//*[text()='Colors:']"));
        System.out.println(page.textContent("//*[text()='Colors:']").equalsIgnoreCase("Colors:"));
        System.out.println(page.innerText("//title[text()='Automation Testing Practice']"));
    }
}
