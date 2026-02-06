import org.openqa.selenium.By;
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


public class ZaraCoatFixed {


    public static WebDriver driver;
    public static String AppUrl = "https://rahulshettyacademy.com/client/#/";

    public static void main(String[] args) throws InterruptedException {
        // TODO Auto-generated method stub

                ChromeOptions options = new ChromeOptions();
                //To set the zoom level in chromedriver as 90%
                options.addArguments("--force-device-scale-factor=0.9");
                options.addArguments("--high-dpi-support=1");

                driver = new ChromeDriver(options);
                driver.get(AppUrl);
                driver.manage().window().maximize();
                Thread.sleep(5000);

                driver.findElement(By.id("userEmail")).sendKeys("karthikeyarao@automation.com");
                driver.findElement(By.id("userPassword")).sendKeys("Test@1234");
                driver.findElement(By.id("login")).click();
                Thread.sleep(5000);


                WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
                String productName = "ZARA COAT 3";
                List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));


                for(WebElement product: products)
                {
                    String name = product.findElement(By.cssSelector("b")).getText();
                    if(name.equals(productName))
                    {
                        product.findElement(By.cssSelector(".card-body button:last-of-type")).click();
                        break; // stop once match is found
                    }
                }

                Thread.sleep(2000);

                //clicking on Cart
                // wait for toast to appear

                wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));


                // wait for loader to disappear
                wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));


                // click CART (not dashboard)

                wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[routerlink*='cart']"))).click();

                wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".cartSection h3")));

                List<WebElement> cartProducts =driver.findElements(By.cssSelector(".cartSection h3"));

                Boolean match = cartProducts.stream().anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(productName));

                Assert.assertTrue(match);

                // click on CartButton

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


                // driver close

                driver.quit();

            }



        }

// Notes
// I modified the code logic as follows.
// In the updated code, we use the ChromeOptions library to set the
// ChromeDriver zoom level to 90% to ensure the product Add to Cart buttons are visible and clickable.
// Since the Angular application sometimes renders elements in a hidden state,
// we also use JavaScriptExecutor or ChromeOptions to adjust the browser zoom programmatically.



