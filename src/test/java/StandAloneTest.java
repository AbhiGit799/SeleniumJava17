import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

public class StandAloneTest {

    public static void main(String[] args) {
        ChromeOptions options1 = new ChromeOptions();
        options1.addArguments("--incognito");

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(options1);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https://rahulshettyacademy.com/client/");

        driver.findElement(By.id("userEmail")).sendKeys("ab12@yopmail.com");
        driver.findElement(By.id("userPassword")).sendKeys("Abc#1234");
        driver.findElement(By.id("login")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait until products are visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));

        List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));

        WebElement prod = products.stream()
                .filter(product -> product.findElement(By.cssSelector("b"))
                        .getText().equals("ADIDAS ORIGINAL"))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Product not found"));

        WebElement addToCartBtn = prod.findElement(By.cssSelector(".card-body button:last-of-type"));

        // ✅ Wait until spinner overlay disappears before clicking
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ngx-spinner-overlay")));

        // Scroll into view (optional, but safe)
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", addToCartBtn);

        // Click the button safely
        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("#toast-container")));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));


        WebElement cartLink = driver.findElement(By.cssSelector("[routerlink*='cart']"));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", cartLink);

        try {
            wait.until(ExpectedConditions.elementToBeClickable(cartLink)).click();
        }
        catch (org.openqa.selenium.ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", cartLink);
        }

        List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));

        boolean match = cartProducts.stream()
                .anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase("ADIDAS ORIGINAL"));

        Assert.assertTrue(match);

        driver.findElement(By.cssSelector(".totalRow button")).click();

        Actions a = new Actions(driver);

        a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "india").build().perform();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));

        driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();


        // Click on Place Order button
        driver.findElement(By.cssSelector(".action__submit")).click();


        // Verify the Order confirmation message

        WebElement confirmation = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".hero-primary")));
        Assert.assertTrue(confirmation.getText().equalsIgnoreCase("THANKYOU FOR THE ORDER."));





    }
}
