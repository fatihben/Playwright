import com.microsoft.playwright.*;

import java.awt.*;

public class P12_Iframe {
    public static void main(String[] args) throws InterruptedException {
        Playwright playwright=Playwright.create();
        Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page=browser.newPage();

        Dimension setScreen=Toolkit.getDefaultToolkit().getScreenSize();
        int width=setScreen.width;
        int height=setScreen.height;
        page.setViewportSize(width,height);

        page.navigate("https://babayigit.net/test/iframe.html");
        //Iframe içine geçiş yapalım

        FrameLocator iframe=page.frameLocator("♯iframe");
        iframe.locator("body").clear();
        Thread.sleep(4000);
        iframe.locator("body").fill("ne yaparsan yap aşk ile yap");
        Thread.sleep(4000);
        System.out.println(page.locator("h1").innerText());
    }
}
