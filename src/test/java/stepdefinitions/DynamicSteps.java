package stepdefinitions;

import base.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class DynamicSteps extends BaseTest {

    WebDriverWait wait;

    @Before
    public void start() {
        setup();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @After
    public void close() {
        tearDown();
    }

    @Given("user opens dynamic properties page")
    public void open_page() {
        driver.get("https://demoqa.com/dynamic-properties");
    }

    @When("user waits for button to be enabled and clicks")
    public void click_enable_button() {
        WebElement enableBtn =
                wait.until(ExpectedConditions.elementToBeClickable(By.id("enableAfter")));
        enableBtn.click();
        System.out.println("Enable button clicked");
    }

    @And("user waits for button to appear and clicks")
    public void click_visible_button() {
        WebElement visibleBtn =
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("visibleAfter")));
        visibleBtn.click();
        System.out.println("Visible button clicked");
    }

    @Then("user verifies color change button")
    public void verify_color_change() {

        WebElement colorBtn = driver.findElement(By.id("colorChange"));

        wait.until(ExpectedConditions.attributeContains(
                By.id("colorChange"),
                "class",
                "text-danger"
        ));

        System.out.println("Color changed successfully!");
    }
}