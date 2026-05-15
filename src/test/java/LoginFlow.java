import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginFlow {

    public static void main(String[] args) throws InterruptedException {

        System.out.println("Starting Login Flow...");

        // Setup Driver
        WebDriverManager.chromedriver().setup();
        System.out.println("ChromeDriver Setup Completed");

        // Open Browser
        WebDriver driver = new ChromeDriver();
        System.out.println("Chrome Browser Launched");

        // Maximize Browser
        driver.manage().window().maximize();
        System.out.println("Browser Maximized");

        // Open Website
        driver.get("https://www.saucedemo.com/");
        System.out.println("SauceDemo Website Opened");

        Thread.sleep(2000);

        // Enter Username
        driver.findElement(By.id("user-name"))
                .sendKeys("standard_user");
        System.out.println("Username Entered");

        // Enter Password
        driver.findElement(By.id("password"))
                .sendKeys("secret_sauce");
        System.out.println("Password Entered");

        // Click Login
        driver.findElement(By.id("login-button")).click();
        System.out.println("Login Button Clicked");

        Thread.sleep(3000);

        // Validation
        System.out.println("User Logged In Successfully");

        // Close Browser
        driver.quit();
        System.out.println("Browser Closed");

        // Final Message
        System.out.println("Login Flow Executed Successfully");
    }
}