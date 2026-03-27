import com.microsoft.playwright.*;

import javax.tools.Tool;
import java.awt.*;
import java.nio.file.Paths;
import java.util.Locale;

public class P07_elementBilgisiAlma {
    public static void main(String[] args) {
        Dimension screanSize= Toolkit.getDefaultToolkit().getScreenSize();
        int width=screanSize.width;
        int height=screanSize.height;
        Playwright playwright=Playwright.create();
        Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page=browser.newPage();
        page.setViewportSize(width,height);
        page.navigate("https://www.testotomasyonu.com");
        //System.out.println(page.textContent(".heading-lg"));
       // Locator topText=page.getByText()
        //System.out.println(topText.innerText());
        page.click(".menu-icon-text");
       page.pdf(new Page.PdfOptions().setPath(Paths.get("D:\\P07.pdf")));
       page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("D:\\C07.png")));

    }
}
