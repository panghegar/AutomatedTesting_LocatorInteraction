import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.swing.*;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Tugas1 {

    static WebDriver driver;

    @BeforeAll
    public static void openBrwoser(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void testHover(){
        driver.get("https://the-internet.herokuapp.com/hovers");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Actions actions = new Actions(driver);
        WebElement firstImage = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".figure img")));
        actions.moveToElement(firstImage).perform();
        WebElement nameElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".figure .figcaption h5")));
        String actualName = nameElement.getText();
        assertEquals("name: user1", actualName);
    }

    @Test
        public void testDragAndDrop(){
        driver.get("https://the-internet.herokuapp.com/drag_and_drop");
        WebElement gambarA = driver.findElement(By.id("column-a"));
        WebElement gambarB = driver.findElement(By.id("column-b"));
        Actions actions = new Actions(driver);
        actions.dragAndDrop(gambarA,gambarB).perform();
        String teksHeaderA = driver.findElement(By.cssSelector("#column-a header")).getText();
        Assertions.assertEquals("B", teksHeaderA, "Drag and drop gagal: A tidak berubah jadi B");
    }

    @Test
    public void testKeyPress(){
        driver.get("https://the-internet.herokuapp.com/key_presses");
        WebElement fieldTarget = driver.findElement(By.id("target"));
        WebElement txtResult = driver.findElement(By.id("result"));
        fieldTarget.sendKeys(Keys.SHIFT);
        Assertions.assertEquals("You entered: SHIFT", txtResult.getText());
    }

    @AfterAll
    public static void closeBrowser(){
        driver.quit();
    }
}
