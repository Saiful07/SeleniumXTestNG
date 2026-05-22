package Base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {

    WebDriver driver;

    public void launchChromeBrowse(){
        driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/login");
        driver.manage().window().maximize();
    }

    public void enterUsername() {
        driver.findElement(By.id("username")).sendKeys("tomsmith");
    }

    public void enterPassword() {
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
    }

    public void clickLoginButton() {
        driver.findElement(By.className("radius")).click();
    }

    public void closeBrowser() {
        driver.quit();
    }
}
