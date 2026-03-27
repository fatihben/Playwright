import com.microsoft.playwright.*;

import java.awt.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class P11_LocatorAssertions {
    public static void main(String[] args) {
        Playwright playwright=Playwright.create();
        Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page=browser.newPage();

        Dimension setScreen=Toolkit.getDefaultToolkit().getScreenSize();
        int width=setScreen.width;
        int height=setScreen.height;
        page.setViewportSize(width,height);

        page.navigate("https://www.ebay.com");

        Locator signinButton=page.getByText("Sign in");
        assertThat(signinButton).containsText("Sign");

        Locator searchBox=page.getByPlaceholder("Search for anything");
        assertThat( searchBox).hasAttribute("type","text");

        assertThat(searchBox).isEditable();
        System.out.println(searchBox.isEditable());
        page.close();browser.close();playwright.close();
    }
}
