import PageObject.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

import java.util.List;

public class StandAloneTest1 {

    public static WebDriver driver;
    public static String AppUrl = "https://rahulshettyacademy.com/client/#/";


    public static void main(String[] args) throws InterruptedException {

        ChromeOptions options = new ChromeOptions();
        //To set the zoom level in chromedriver as 90%
        options.addArguments("--force-device-scale-factor=0.9");
        options.addArguments("--high-dpi-support=1");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();


        LandingPage landingPage = new LandingPage(driver);
        landingPage.goTo(AppUrl);
        Thread.sleep(5000);
        landingPage.loginApplication("karthikeyarao@automation.com","Test@1234");


        Thread.sleep(5000);

        ProductCatalague productCatalague = new ProductCatalague(driver);
        String productName = "ZARA COAT 3";
        List<WebElement> products = productCatalague.getProductList();
        productCatalague.addProductToCart(productName);

        productCatalague.goToCartPage();

        CartPage cartPage = new CartPage(driver);
        Boolean match = cartPage.VerifyProductDisplay(productName);

        //Validation can't go to Pageojbect files.
        Assert.assertTrue(match);
        CheckoutPage checkoutPage = cartPage.goToCheckout();

        checkoutPage.selectCountry("India");

        ConfirmationPage confirmationPage = checkoutPage.submitOrder();


        String confirmMessage = confirmationPage.getConfirmationMessage();

        Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));

        driver.close();

    }
}
