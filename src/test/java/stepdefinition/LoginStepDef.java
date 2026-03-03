package stepdefinition;

import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepDef {
    WebDriver driver;
    WebDriverWait wait;
    
    
    
    @Given("User is on login page")
    public void user_is_on_login_page() {
        // Initialize driver and wait
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
    }
    
    @When("User enters {string} and {string}")
    public void user_enters_and(String strUser, String strPwd) {
    	driver.findElement(By.id("user-name")).sendKeys(strUser);
      driver.findElement(By.id("password")).sendKeys(strPwd);
      WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.id("login-button")));
      element.click();
    }

//    @When("User enters credentials")
//    public void user_enters_credentials() {
//        // Note: 'standard_user' is the correct username for SauceDemo, not 'standard_user1'
//        driver.findElement(By.id("user-name")).sendKeys("standard_user");
//        driver.findElement(By.id("password")).sendKeys("secret_sauce");
//        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.id("login-button")));
//        element.click();
//    }

    @Then("Should display list page")
    public void should_display_list_page() {
        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span.title")));
        Assert.assertTrue(header.isDisplayed(), "Inventory page header not displayed!");
    }

//    @When("User enters invalid credentials")
//    public void user_enters_invalid_credentials() {
//        driver.findElement(By.id("user-name")).sendKeys("invalid_user");
//        driver.findElement(By.id("password")).sendKeys("wrong_password");
//        driver.findElement(By.id("login-button")).click();
//    }

    @Then("Should display error message")
    public void Should_display_error_message() {
        WebElement errMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.error-message-container.error")));
        Assert.assertTrue(errMsg.isDisplayed());
    }
    
//    @When("User add Item")
//    public void user_add_item() {
//        WebElement item1 = wait.until(ExpectedConditions.elementToBeClickable(By.id("add-to-cart-sauce-labs-backpack")));
//        item1.click();
//    }
    
    @Given("User enters credentials")
    public void user_enters_credentials(io.cucumber.datatable.DataTable dataTable) {
        // 1. Get data from Map
        List<Map<String, String>> users = dataTable.asMaps(String.class, String.class);
        String strUser = users.get(0).get("username");
        String strPwd = users.get(0).get("password");

        // 2. Enter Username
        WebElement uName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));
        uName.clear();
        uName.sendKeys(strUser);

        // 3. Enter Password (FIXED: changed uName to pwd)
        WebElement pwd = driver.findElement(By.id("password"));
        pwd.clear();
        pwd.sendKeys(strPwd);

        // 4. Click Login
        driver.findElement(By.id("login-button")).click();
    }

    @When("User add Item")
    public void user_add_item(io.cucumber.datatable.DataTable dataTable) {
        // 1. Ensure "itemname" matches your Feature file header exactly
        List<Map<String, String>> items = dataTable.asMaps(String.class, String.class);
        String itemName = items.get(0).get("itemname");

        // 2. Click the Item Link
        String itemXpath = "//div[contains(text(), '" + itemName + "')]";
        WebElement itemElem = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(itemXpath)));
        itemElem.click();

        // 3. Click the Add to Cart button 
        // Note: On SauceDemo details page, the ID is usually "add-to-cart"
        WebElement addBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("add-to-cart")));
        addBtn.click();
    }
    
    
    @Then("Item should be added to cart")
    public void Item_should_be_added_to_cart() {
        driver.findElement(By.cssSelector("a.shopping_cart_link")).click();
        WebElement items = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("item_4_title_link")));
        Assert.assertTrue(items.isDisplayed());
    }
        
    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            try {
                TakesScreenshot screen = (TakesScreenshot) driver;
                byte[] png = screen.getScreenshotAs(OutputType.BYTES);
                scenario.attach(png, "image/png", "Failed_Screenshot");
            } catch (Exception e) {
                System.out.println("Exception while taking screenshot: " + e.getMessage());
            }
        }
        if (driver != null) {
            driver.quit();
        }
    }
}