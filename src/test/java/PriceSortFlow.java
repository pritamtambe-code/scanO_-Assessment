import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PriceSortFlow {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");

        driver.findElement(By.id("password")).sendKeys("secret_sauce");

        driver.findElement(By.id("login-button")).click();

        Thread.sleep(2000);

        driver.findElement(By.className("product_sort_container")).click();

        Thread.sleep(1000);

        driver.findElement(By.xpath("//option[text()='Price (low to high)']")).click();

        Thread.sleep(3000);

        System.out.println("Price Sorted Low To High");

        driver.quit();
    }
}