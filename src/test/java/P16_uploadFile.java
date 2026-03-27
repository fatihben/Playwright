import com.microsoft.playwright.*;

import java.awt.*;
import java.nio.file.Path;
import java.nio.file.Paths;

public class P16_uploadFile {
    public static void main(String[] args) {
      singleUploadTest();
        multipleUploadTest();
    }

        public static void singleUploadTest () {
            Playwright playwright = Playwright.create();
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            Page page = browser.newPage();

            Dimension setScreen = Toolkit.getDefaultToolkit().getScreenSize();
            int width = setScreen.width;
            int height = setScreen.height;
            page.setViewportSize(width, height);

            page.navigate("https://the-internet.herokuapp.com/upload");
            Locator choseFileButton = page.locator("//*[@id='file-upload']");

            choseFileButton.setInputFiles(Paths.get("C:\\Users\\DELL\\IdeaProjects\\playwright\\src\\test\\java\\utilities\\C07.png"));
            page.locator("//*[@id='file-submit']").click();

        }
        public static void multipleUploadTest () {
            Playwright playwright = Playwright.create();
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            Page page = browser.newPage();

            Dimension setScreen = Toolkit.getDefaultToolkit().getScreenSize();
            int width = setScreen.width;
            int height = setScreen.height;
            page.setViewportSize(width, height);

            page.navigate("https://demo.automationtesting.in/FileUpload.html");
            Locator choseFileButton = page.locator("//*[@id='input-4']");
            choseFileButton.setInputFiles(new Path[]{Paths.get("C:\\Users\\DELL\\IdeaProjects\\playwright\\src\\test\\java\\utilities\\C07.png"),
                    Paths.get("C:\\Users\\DELL\\IdeaProjects\\playwright\\src\\test\\java\\utilities\\P07.pdf")
            });
            page.locator("//*[text()='Upload']").click();
        }
    }
