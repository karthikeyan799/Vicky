package testing_framework;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class logintest {

    @Test
    public void openGoogle() {
        // Automatically download and setup the correct chromedriver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.facebook.com");
        System.out.println("✅ Browser launched and navigated to Google");
        driver.manage().window().maximize();

        try {
            Thread.sleep(5000); // Wait to visually confirm browser
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        driver.quit();
    }

    @Test
    public void testPrint() {
        System.out.println("✅ Test executed successfully via Maven!");
    }
}