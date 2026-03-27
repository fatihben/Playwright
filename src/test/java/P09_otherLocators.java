import com.microsoft.playwright.*;

import java.awt.*;

public class P09_otherLocators {
    public static void main(String[] args) {
        Playwright playwright=Playwright.create();
        Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page= browser.newPage();

        Dimension screenSize=Toolkit.getDefaultToolkit().getScreenSize();
        int width=screenSize.width;
        int height=screenSize.height;
        page.setViewportSize(width,height);
page.navigate("https://getir.com");
        //CSS matching text
        //1-has-text
        Locator logintext=page.locator("h5:has-text('Giriş yap veya kayıt ol')");
        System.out.println("1.text yöntemi: "+logintext.innerText());
        //2.text
        System.out.println("2.text yöntemi "+page.locator("h5:has-text('Giriş yap veya kayıt ol')").innerText());

        //CSS : Elements matching
        Locator lognButton=page.locator("button:has-text('Telefon numarası ile devam et')");

        System.out.println(lognButton.innerText());

        Locator loginBox=page.locator(":nth-match(:text('Giriş yap'),1");
        System.out.println(loginBox.innerText());

    }
}
