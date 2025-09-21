import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LatihanTest {
    @Test
    public void testStart(){
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");
        driver.manage().window().maximize();
        System.out.println(driver.getTitle());
//        asserttion
//        driver.close();
//        driver close season ditutup
        driver.quit();
//        driver quit season dihapus
    }
}
