import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumTest {
    public static void main(String[] args) {
        try {
            WebDriver driver = new ChromeDriver();
            driver.get("https://google.com");
            System.out.println("Selenium works!");
            driver.quit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}