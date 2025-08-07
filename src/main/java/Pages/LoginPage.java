package Pages;


import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private AndroidDriver driver;
    final WebDriverWait wait;


    public LoginPage(AndroidDriver driver) {
        if (driver == null) {
            throw new IllegalArgumentException("Driver cannot be null");
        }
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(60));
    }

    private final By skipbutton = By.xpath("//android.widget.Button[@content-desc=\"Skip\"]");

    public void Loginapp() throws Exception {
        wait.until(ExpectedConditions.visibilityOfElementLocated(skipbutton));
        driver.findElement(skipbutton).click();
    }
}
