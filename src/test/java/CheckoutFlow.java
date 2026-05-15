import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckoutFlow {

    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");


        driver.findElement(By.id("user-name")).sendKeys("standard_user");

        driver.findElement(By.id("password")).sendKeys("secret_sauce");

        driver.findElement(By.id("login-button")).click();

        Thread.sleep(2000);

        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();


        driver.findElement(By.className("shopping_cart_link")).click();

        Thread.sleep(2000);


        driver.findElement(By.id("checkout")).click();

        Thread.sleep(2000);


        driver.findElement(By.id("first-name")).sendKeys("Pritam");

        driver.findElement(By.id("last-name")).sendKeys("Patil");

        driver.findElement(By.id("postal-code")).sendKeys("411001");


        driver.findElement(By.id("continue")).click();

        Thread.sleep(2000);


        driver.findElement(By.id("finish")).click();

        Thread.sleep(3000);

        System.out.println("Checkout Completed");

        driver.quit();
    }
}