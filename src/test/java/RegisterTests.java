package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.RegisterPage;
import java.time.Duration;

public class RegisterTests {
    WebDriver driver;
    RegisterPage registerPage;

    @BeforeMethod
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://parabank.parasoft.com/parabank/register.htm");
        registerPage = new RegisterPage(driver);
    }

    // --- CASE 1: TC_REG_001 (Successful Registration) ---
    @Test(priority = 1)
    public void testRegistrationSuccess() {
        // Generating a unique username to avoid conflicts
        String timestamp = String.valueOf(System.currentTimeMillis());
        String dynamicUser = "Tester" + timestamp.substring(timestamp.length() - 5);

        fillForm("John", "Doe", "123 Test St", "London", "UK", "NW1", "555-0199", "999-00-1111", dynamicUser);
        registerPage.registerButton.click();

        Assert.assertTrue(driver.getPageSource().contains("successfully"), "ERROR: Registration success message not found!");
        System.out.println("TC_REG_001: Registration successful for user: " + dynamicUser);
    }

    // --- CASE 2: TC_REG_002 (Duplicate Username Error) ---
    @Test(priority = 2)
    public void testDuplicateUsernameError() {
        // Using a predefined anonymous username to trigger validation
        fillForm("Jane", "Doe", "456 Automation Ave", "Bristol", "UK", "BS1", "555-0200", "999-00-2222", "existing_qa_tester");
        registerPage.registerButton.click();

        Assert.assertTrue(driver.getPageSource().contains("already exists"), "ERROR: Duplicate username validation message not displayed!");
        System.out.println("TC_REG_002: Duplicate Username validation test PASSED.");
    }

    // --- CASE 3: TC_REG_003 (Empty Required Fields) ---
    @Test(priority = 3)
    public void testMissingFieldsError() {
        // Clicking register without filling the form
        registerPage.registerButton.click();

        Assert.assertTrue(driver.getPageSource().contains("is required"), "ERROR: Required field validation messages missing!");
        System.out.println("TC_REG_003: Missing Fields validation test PASSED.");
    }

    // --- CASE 4: TC_REG_007 (Special Characters in Name) ---
    @Test(priority = 4)
    public void testSpecialCharactersInName() {
        fillForm("?!*", "!!!", "Data Blvd", "New York", "NY", "10001", "000", "000", "SpecChar" + System.currentTimeMillis());
        registerPage.registerButton.click();

        // This test will likely fail on ParaBank - useful for bug reporting
        boolean hasError = driver.getPageSource().contains("invalid") || driver.getPageSource().contains("error");
        Assert.assertTrue(hasError, "BUG FOUND: System accepts special characters in name fields without error.");
    }

    // Utility method to keep the test code clean
    private void fillForm(String fName, String lName, String addr, String city, String state, String zip, String phone, String ssn, String user) {
        registerPage.firstName.sendKeys(fName);
        registerPage.lastName.sendKeys(lName);
        registerPage.address.sendKeys(addr);
        registerPage.city.sendKeys(city);
        registerPage.state.sendKeys(state);
        registerPage.zipCode.sendKeys(zip);
        registerPage.phoneNumber.sendKeys(phone);
        registerPage.ssn.sendKeys(ssn);
        registerPage.username.sendKeys(user);
        registerPage.password.sendKeys("SafePass123!");
        registerPage.confirmPassword.sendKeys("SafePass123!");
    }

    @AfterMethod
    public void tearDown() {
        try { Thread.sleep(2000); } catch (InterruptedException e) { e.printStackTrace(); }
        if (driver != null) {
            driver.quit();
        }
    }
}