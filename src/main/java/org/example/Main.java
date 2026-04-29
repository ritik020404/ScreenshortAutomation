package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import java.io.File;
import org.apache.commons.io.FileUtils;

public class Main {
    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        String[] sites = {
                "https://www.google.com",
                "https://www.youtube.com",
                "https://www.github.com"
        };

        File folder = new File("C:\\Users\\HELLO\\Desktop\\screenshots");
        if (!folder.exists()) folder.mkdir();

        for (int i = 0; i < sites.length; i++) {

            driver.get(sites[i]);
            Thread.sleep(2000);

            long time = System.currentTimeMillis();
            String name = sites[i].replace("https://www.", "").replace(".com", "");

            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File("C:\\Users\\HELLO\\Desktop\\screenshots\\" + name + "_" + time + ".png");

            FileUtils.copyFile(src, dest);

            System.out.println("Screenshot saved for: " + name);
        }

        driver.quit();
    }
}