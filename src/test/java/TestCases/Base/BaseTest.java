package TestCases.Base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import java.net.URI;
import java.net.URL;

public class BaseTest {
    public static AndroidDriver driver;
    public URL url;

    private static AppiumDriverLocalService server;

    @BeforeSuite
    public void setUpAppiumServer(){
        AppiumServiceBuilder builder = new AppiumServiceBuilder();
        builder.withArgument(() -> "--log-level", "warn");
        server =  AppiumDriverLocalService.buildService(builder);
        server.start();
    }

    @AfterSuite
    public void TearDownAppiumServer(){
        server.stop();
    }


    public void setUp() {
        try {
            url = URI.create("http://192.168.68.182:4723/").toURL();

            UiAutomator2Options options = new UiAutomator2Options()
                    .setUdid("7f28958f538d")
                    .setAppPackage("com.outshade.sacredgroves")
                    .setAppActivity("com.outshade.sacredgroves.MainActivity");
            
            driver = new AndroidDriver(url, options);
            System.out.println("Driver initialized successfully");
        } catch (Exception e) {
            System.err.println("Failed to initialize driver: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Driver initialization failed", e);
        }
    }
}