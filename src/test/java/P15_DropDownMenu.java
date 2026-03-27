import com.microsoft.playwright.*;
import com.microsoft.playwright.options.SelectOption;

import java.awt.*;

public class P15_DropDownMenu {
    public static void main(String[] args) throws InterruptedException {
        Playwright playwright=Playwright.create();
        Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page=browser.newPage();

        Dimension setScreen=Toolkit.getDefaultToolkit().getScreenSize();
        int width=setScreen.width;
        int height=setScreen.height;
        page.setViewportSize(width,height);
        page.navigate("https://www.ebay.com");
        Locator selectCatagory= page.getByLabel("Select a category for search");
        Thread.sleep(2000);
        //Selectbyvalue
        selectCatagory.selectOption("1");
        Thread.sleep(2000);

        //SelectbyLAbel
        selectCatagory.selectOption("Travel");
        selectCatagory.selectOption(new SelectOption().setLabel("Travel"));
    }
}
