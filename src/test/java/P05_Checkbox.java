import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import java.awt.*;

public class P05_Checkbox {
    public static void main(String[] args) throws InterruptedException {
        //span[@aria-label='Select Home']
        Dimension screenSize=Toolkit.getDefaultToolkit().getScreenSize();
        int widht=screenSize.width;
        int height=screenSize.height;
        Playwright playwright=Playwright.create();
        Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(50));
        Page page= browser.newPage();
        page.setViewportSize(widht,height);
        page.navigate("https://demoqa.com/checkbox");
        page.check("//span[@aria-label='Select Home']");
        Thread.sleep(5000);
        page.uncheck("//span[@aria-label='Select Home']");

    }
}
