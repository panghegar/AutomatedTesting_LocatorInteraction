import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Latihan2Test {
    @Test
    public void testEdge() {
        WebDriver driver = new EdgeDriver();
        driver.get("https://www.bing.com/");
        driver.manage().window().maximize();
        WebElement searchBar = driver.findElement(By.id("sb_form_q"));
        searchBar.sendKeys("Wisnu Aji");
        WebElement searchForm = driver.findElement(By.id("sb_form"));
        searchForm.submit();
    }

    @Test
    public void loginSauceDemo(){
        WebDriver driver = new EdgeDriver();
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();

        WebElement fieldUsername = driver.findElement(By.id("user-name"));
        WebElement fieldPassword = driver.findElement(By.id("password"));
        WebElement loginBtn = driver.findElement(By.id("login-button"));

        fieldUsername.sendKeys("standard_user");
        fieldPassword.sendKeys("secret_sauce");
        loginBtn.click();

        WebElement titleProduct = driver.findElement(By.className("title"));
        String title = titleProduct.getText();
        System.out.println(title);
        Assertions.assertEquals("Products", title);
    }
}
