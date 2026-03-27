import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import java.awt.*;
import java.nio.file.Paths;

public class P18_screenShot {
    public static void main(String[] args) throws InterruptedException {
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();

        Dimension setScreen = Toolkit.getDefaultToolkit().getScreenSize();
        int width = setScreen.width;
        int height = setScreen.height;
        page.setViewportSize(width, height);
        page.navigate("https://babayigit.net");
        Thread.sleep(4000);

        String dosyaYolu="d:\\"+"1.jpg";
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(dosyaYolu)).setFullPage(true));

        //Tüm sayfanın fotosunu alma
    }
}
