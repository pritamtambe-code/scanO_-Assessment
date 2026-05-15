import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class InvalidLoginFlow {

    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name")).sendKeys("wrong_user");

        driver.findElement(By.id("password")).sendKeys("wrong_pass");

        driver.findElement(By.id("login-button")).click();

        Thread.sleep(2000);

        System.out.println("Invalid Login Tested");

        driver.quit();
    }
}