import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SortAZFlow {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");


        driver.findElement(By.id("user-name")).sendKeys("standard_user");

        driver.findElement(By.id("password")).sendKeys("secret_sauce");

        driver.findElement(By.id("login-button")).click();

        Thread.sleep(2000);


        WebElement dropdown = driver.findElement(By.className("product_sort_container"));

        dropdown.click();

        Thread.sleep(1000);

        driver.findElement(By.xpath("//option[text()='Name (A to Z)']")).click();

        Thread.sleep(3000);

        System.out.println("Products Sorted A-Z");

        driver.quit();
    }
}