import io.cucumber.java.After;
import io.cucumber.java.en.*;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class loginSteps {
    // Define a constant for the wait timeout duration
    private static final Duration WAIT_TIMEOUT = Duration.ofSeconds(15);
    // Define a constant for the duration to wait for the success page to display
    private static final Duration SUCCESS_PAGE_DISPLAY_TIME = Duration.ofSeconds(3);
    private static final Duration ERROR_MESSAGE_DISPLAY_TIME = Duration.ofSeconds(3);
    private WebDriver driver;

    @Given("User is on the login page")
    public void user_is_on_the_login_page() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://ndosisimplifiedautomation.vercel.app");

         WebDriverWait wait = new WebDriverWait(driver, WAIT_TIMEOUT);
         wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[.//span[normalize-space()='Login']]"))).click();
         wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-email")));
    }

    @When("User enters an email {string}")
    public void user_enters_valid_email(String email) {
        new WebDriverWait(driver, WAIT_TIMEOUT)
                .until(ExpectedConditions.visibilityOfElementLocated(By.id("login-email")))
                .sendKeys(email);
    }

    @And("User enters a password {string}")
    public void user_enters_valid_password(String password) {
        new WebDriverWait(driver, WAIT_TIMEOUT)
                .until(ExpectedConditions.visibilityOfElementLocated(By.id("login-password")))
                .sendKeys(password);
    }

    @And("User clicks on the submit button")
    public void user_clicks_on_the_submit_button() {
        new WebDriverWait(driver, WAIT_TIMEOUT)
                .until(ExpectedConditions.elementToBeClickable(By.id("login-submit")))
                .click();
    }

    @Then("User should be logged in successfully")
    public void user_should_be_logged_in_successfully() throws InterruptedException {
        new WebDriverWait(driver, WAIT_TIMEOUT)
                .until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[normalize-space()='Welcome']")));
        Thread.sleep(SUCCESS_PAGE_DISPLAY_TIME.toMillis());
    }
    @Then("User should see an error {string}")
    public void user_should_see_an_error_message(String message) throws InterruptedException {
        Alert alert = new WebDriverWait(driver, WAIT_TIMEOUT)
                .until(ExpectedConditions.alertIsPresent());
        String alertMessage = alert.getText();
        Thread.sleep(ERROR_MESSAGE_DISPLAY_TIME.toMillis());
        alert.accept();
        Assert.assertEquals(alertMessage, message);
    }

    @After
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
