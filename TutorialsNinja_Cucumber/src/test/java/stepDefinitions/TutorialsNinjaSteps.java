package stepDefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class TutorialsNinjaSteps {

    WebDriver driver;

    String regEmail = "nishantkkkt7008@gmail.com";
    String regPassword = "sonu88007";

    String loginEmail = "nishantkkkt7008@gmail.com";
    String loginPassword = "sonu88007";

    @Given("user opens TutorialsNinja website")
    public void user_opens_tutorials_ninja_website() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://tutorialsninja.com/demo/");
    }

    @When("user clicks on My Account and Register")
    public void user_clicks_on_my_account_and_register() {

        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.linkText("Register")).click();
    }

    @When("user enters registration details")
    public void user_enters_registration_details() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-firstname")))
                .sendKeys("Nishant");

        driver.findElement(By.id("input-lastname")).sendKeys("Kumar");
        driver.findElement(By.id("input-email")).sendKeys(regEmail);
        driver.findElement(By.id("input-telephone")).sendKeys("7376543210");
        driver.findElement(By.id("input-password")).sendKeys(regPassword);
        driver.findElement(By.id("input-confirm")).sendKeys(regPassword);
        driver.findElement(By.name("agree")).click();
        driver.findElement(By.xpath("//input[@value='Continue']")).click();
    }

    @Then("registration should be completed")
    public void registration_should_be_completed() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h1[contains(text(),'Your Account Has Been Created')]")));

        System.out.println("Registration completed");

        Thread.sleep(2000);
        driver.quit();
    }

    @When("user clicks on My Account and Login")
    public void user_clicks_on_my_account_and_login() {

        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.linkText("Login")).click();
    }

    @When("user enters valid email and password")
    public void user_enters_valid_email_and_password() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-email")))
                .sendKeys(loginEmail);

        driver.findElement(By.id("input-password")).sendKeys(loginPassword);
        driver.findElement(By.xpath("//input[@value='Login']")).click();
    }

    @Then("login should be successful")
    public void login_should_be_successful() throws InterruptedException {

        Thread.sleep(2000);

        if (driver.getPageSource().contains("Warning: No match for E-Mail Address and/or Password")) {
            Assert.fail("Login failed: Email/password website par registered nahi hai.");
        }

        Assert.assertTrue(driver.getPageSource().contains("Edit your account information"));

        System.out.println("Login successful");

        Thread.sleep(2000);
        driver.quit();
    }

    @When("user searches product {string}")
    public void user_searches_product(String product) {

        driver.findElement(By.name("search")).sendKeys(product);
        driver.findElement(By.name("search")).sendKeys(Keys.ENTER);
    }

    @Then("product should be displayed")
    public void product_should_be_displayed() throws InterruptedException {

        Assert.assertTrue(driver.getPageSource().contains("iPhone"));

        System.out.println("Product searched successfully");

        Thread.sleep(2000);
        driver.quit();
    }

    @When("user adds product to cart")
    public void user_adds_product_to_cart() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='Add to Cart']"))).click();
    }

    @Then("product should be added to cart")
    public void product_should_be_added_to_cart() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class,'alert-success')]")));

        System.out.println("Product added to cart");

        Thread.sleep(2000);
        driver.quit();
    }

    @When("user logout from account")
    public void user_logout_from_account() {

        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.linkText("Logout")).click();
    }

    @Then("logout should be successful")
    public void logout_should_be_successful() throws InterruptedException {

        Assert.assertTrue(driver.getPageSource().contains("Account Logout"));

        System.out.println("Logout successful");

        Thread.sleep(2000);
        driver.quit();
    }
}