import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class Tugas2Test {

    static WebDriver driver;

    @BeforeAll
    public static void openBrowser() {
//        1. Launch browser
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void testCreateAcount(){

//        2. Navigate url
        driver.get("https://automationexercise.com/");
//        3. Verifikasi beranda berhasil masuk
        Assertions.assertEquals("https://automationexercise.com/", driver.getCurrentUrl());
//        4. Click signin/up
        WebElement signupLoginBtn = driver.findElement(By.xpath("//a[@href='/login']"));
        signupLoginBtn.click();
//        5. Verify 'New User Signup!' is visible
        WebElement newUserText = driver.findElement(By.xpath("//h2[text()='New User Signup!']"));
        assertTrue(newUserText.isDisplayed());
//        6. Enter name and email address
        WebElement fieldName = driver.findElement(By.name("name"));
        WebElement fieldEmail = driver.findElement(By.xpath("//input[@data-qa='signup-email']"));
        String uniqueEmail = "rahmat" + System.currentTimeMillis() + "@gmail.com";
        fieldName.sendKeys("rahmat");
        fieldEmail.sendKeys(uniqueEmail);
//        7. Click 'Signup' button
        WebElement signUpBtn = driver.findElement(By.xpath("//button[text()='Signup']"));
        signUpBtn.click();
//        8. Verify that 'ENTER ACCOUNT INFORMATION' is visible
        WebElement accountInformation = driver.findElement(By.className("login-form")).findElement(By.tagName("b"));
        Assertions.assertEquals("ENTER ACCOUNT INFORMATION", accountInformation.getText());
//        9. Fill details: Title, Name, Email, Password, Date of birth
        WebElement radioMr = driver.findElement(By.id("id_gender1"));
        WebElement fieldPassword = driver.findElement(By.id("password"));

        WebElement dayDropdown = driver.findElement(By.id("days"));
        WebElement monthDropdown = driver.findElement(By.id("months"));
        WebElement yearDropdown = driver.findElement(By.id("years"));

        Select selectDay = new Select(dayDropdown);
        Select selectMonth = new Select(monthDropdown);
        Select selectYear = new Select(yearDropdown);

        selectDay.selectByValue("5");
        selectMonth.selectByValue("3");
        selectYear.selectByValue("2000");

        radioMr.click();
        fieldPassword.sendKeys("abc");
//        10. Select checkbox 'Sign up for our newsletter!'
        WebElement checkboxNewsletter = driver.findElement(By.id("newsletter"));
        checkboxNewsletter.click();
//        11. Select checkbox 'Receive special offers from our partners!'
        WebElement checkboxspecial = driver.findElement(By.id("optin"));
        checkboxspecial.click();
//        12. Fill details: First name, Last name, Company, Address, Address2, Country, State, City, Zipcode, Mobile Number
        WebElement fieldFirstName = driver.findElement(By.id("first_name"));
        WebElement fieldLastName = driver.findElement(By.id("last_name"));
        WebElement fieldCompany = driver.findElement(By.id("company"));
        WebElement fieldAddress1 = driver.findElement(By.id("address1"));
        WebElement fieldAddress2 = driver.findElement(By.id("address2"));
        WebElement fieldState = driver.findElement(By.id("state"));
        WebElement fieldCity = driver.findElement(By.id("city"));
        WebElement fieldZipCode = driver.findElement(By.id("zipcode"));
        WebElement fieldMobileNumber = driver.findElement(By.id("mobile_number"));
        WebElement countryDropdown = driver.findElement(By.id("country"));

        fieldFirstName.sendKeys("Rahmat");
        fieldLastName.sendKeys("Nur");
        fieldCompany.sendKeys("ugm");
        fieldAddress1.sendKeys("Piyungan");
        fieldAddress2.sendKeys("Bulaksumur");
        fieldState.sendKeys("Jogja");
        fieldCity.sendKeys("Bantul");
        fieldZipCode.sendKeys("47467");
        fieldMobileNumber.sendKeys("1234567890");
        Select selectCountry = new  Select(countryDropdown);
        selectCountry.selectByValue("Singapore");

//        13. Click 'Create Account button'
        WebElement btnCreateAccount = driver.findElement(By.xpath("//button[@data-qa='create-account']"));
        btnCreateAccount.click();

//        14. Verify that 'ACCOUNT CREATED!' is visible
        WebElement accountCreated = driver.findElement(By.cssSelector("[data-qa='account-created']"));
        assertTrue(accountCreated.isDisplayed());
        assertTrue(accountCreated.getText().contains("ACCOUNT CREATED!"));

//        15. Click 'Continue' button
        WebElement btnContinue = driver.findElement(By.xpath("//a[@data-qa='continue-button']"));
        btnContinue.click();

//        16. Verify that 'Logged in as username' is visible
        WebElement loggedInText = driver.findElement(By.xpath("//a[contains(text(),'Logged in as')]"));
        Assertions.assertTrue(loggedInText.isDisplayed());
    }

    @Test
    public void testDeleteAcount(){

//        2. Navigate url
        driver.get("https://automationexercise.com/");
//        3. Verifikasi beranda berhasil masuk
        Assertions.assertEquals("https://automationexercise.com/", driver.getCurrentUrl());
//        4. Click signin/up
        WebElement signupLoginBtn = driver.findElement(By.xpath("//a[@href='/login']"));
        signupLoginBtn.click();
//        5. Verify 'New User Signup!' is visible
        WebElement newUserText = driver.findElement(By.xpath("//h2[text()='New User Signup!']"));
        assertTrue(newUserText.isDisplayed());
//        6. Enter name and email address
        WebElement fieldName = driver.findElement(By.name("name"));
        WebElement fieldEmail = driver.findElement(By.xpath("//input[@data-qa='signup-email']"));
        String uniqueEmail = "rahmat" + System.currentTimeMillis() + "@gmail.com";
        fieldName.sendKeys("rahmat");
        fieldEmail.sendKeys(uniqueEmail);
//        7. Click 'Signup' button
        WebElement signUpBtn = driver.findElement(By.xpath("//button[text()='Signup']"));
        signUpBtn.click();
//        8. Verify that 'ENTER ACCOUNT INFORMATION' is visible
        WebElement accountInformation = driver.findElement(By.className("login-form")).findElement(By.tagName("b"));
        Assertions.assertEquals("ENTER ACCOUNT INFORMATION", accountInformation.getText());

//        9. Fill details: Title, Name, Email, Password, Date of birth
        WebElement radioMr = driver.findElement(By.id("id_gender1"));
        WebElement fieldPassword = driver.findElement(By.id("password"));

        WebElement dayDropdown = driver.findElement(By.id("days"));
        WebElement monthDropdown = driver.findElement(By.id("months"));
        WebElement yearDropdown = driver.findElement(By.id("years"));

        Select selectDay = new Select(dayDropdown);
        Select selectMonth = new Select(monthDropdown);
        Select selectYear = new Select(yearDropdown);

        selectDay.selectByValue("5");
        selectMonth.selectByValue("3");
        selectYear.selectByValue("2000");

        radioMr.click();
        fieldPassword.sendKeys("abc");
//        10. Select checkbox 'Sign up for our newsletter!'
        WebElement checkboxNewsletter = driver.findElement(By.id("newsletter"));
        checkboxNewsletter.click();
//        11. Select checkbox 'Receive special offers from our partners!'
        WebElement checkboxspecial = driver.findElement(By.id("optin"));
        checkboxspecial.click();
//        12. Fill details: First name, Last name, Company, Address, Address2, Country, State, City, Zipcode, Mobile Number
        WebElement fieldFirstName = driver.findElement(By.id("first_name"));
        WebElement fieldLastName = driver.findElement(By.id("last_name"));
        WebElement fieldCompany = driver.findElement(By.id("company"));
        WebElement fieldAddress1 = driver.findElement(By.id("address1"));
        WebElement fieldAddress2 = driver.findElement(By.id("address2"));
        WebElement fieldState = driver.findElement(By.id("state"));
        WebElement fieldCity = driver.findElement(By.id("city"));
        WebElement fieldZipCode = driver.findElement(By.id("zipcode"));
        WebElement fieldMobileNumber = driver.findElement(By.id("mobile_number"));
        WebElement countryDropdown = driver.findElement(By.id("country"));

        fieldFirstName.sendKeys("Rahmat");
        fieldLastName.sendKeys("Nur");
        fieldCompany.sendKeys("ugm");
        fieldAddress1.sendKeys("Piyungan");
        fieldAddress2.sendKeys("Bulaksumur");
        fieldState.sendKeys("Jogja");
        fieldCity.sendKeys("Bantul");
        fieldZipCode.sendKeys("47467");
        fieldMobileNumber.sendKeys("1234567890");
        Select selectCountry = new  Select(countryDropdown);
        selectCountry.selectByValue("Singapore");

//        13. Click 'Create Account button'
        WebElement btnCreateAccount = driver.findElement(By.xpath("//button[@data-qa='create-account']"));
        btnCreateAccount.click();

//        14. Verify that 'ACCOUNT CREATED!' is visible
        WebElement accountCreated = driver.findElement(By.cssSelector("[data-qa='account-created']"));
        assertTrue(accountCreated.isDisplayed());
        assertTrue(accountCreated.getText().contains("ACCOUNT CREATED!"));

//        15. Click 'Continue' button
        WebElement btnContinue = driver.findElement(By.xpath("//a[@data-qa='continue-button']"));
        btnContinue.click();

//        16. Verify that 'Logged in as username' is visible
        WebElement loggedInText = driver.findElement(By.xpath("//a[contains(text(),'Logged in as')]"));
//        WebElement loggedInText = driver.findElement(By.xpath("//a[contains('Logged in as') and .//b[text()='rahmat']]"));
        Assertions.assertTrue(loggedInText.isDisplayed());
//        17. Click 'Delete Account' button
        WebElement btnDeleteAccount = driver.findElement(By.xpath("//a[contains(text(),'Delete Account')]"));
        btnDeleteAccount.click();
//        18. Verify that 'ACCOUNT DELETED!' is visible and click 'Continue' button
        WebElement txtAccountDeleted = driver.findElement(By.xpath("//h2[@data-qa='account-deleted']"));
        txtAccountDeleted.isDisplayed();
    }

    @AfterAll
    public static void closeBrowser(){
        driver.quit();
    }
}
