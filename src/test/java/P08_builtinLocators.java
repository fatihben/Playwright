import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

import java.awt.*;

import static com.microsoft.playwright.options.AriaRole.HEADING;

public class P08_builtinLocators {
    public static void main(String[] args) throws InterruptedException {

        Playwright playwright=Playwright.create();
        Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page=browser.newPage();
        Dimension screanSize= Toolkit.getDefaultToolkit().getScreenSize();
        int width=screanSize.width;
        int height=screanSize.height;
        page.setViewportSize(width,height);
        page.navigate("https:\\getir.com");
       //getbyText
        Locator loginTExt= page.getByText("Giriş yap veya kayıt ol");
        System.out.println("1.TEXT: "+loginTExt.innerText());

        //getbyRole
        //Locator logintext2=page.getByRole(HEADING,new Page.GetByRoleOptions().setName("Giriş yap veya kayıt ol"));

        //getbyPlaceHolder
        page.getByPlaceholder("Telefon Numarası").fill("5611122");
        Thread.sleep(4000);


        //getbyTestId
        page.getByTestId("button").last().click();


    }
}
