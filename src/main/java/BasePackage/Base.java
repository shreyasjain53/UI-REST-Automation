package BasePackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.*;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class Base {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return driver.get();
    }

    
    public void launchBrowser() {
        String browser = "chrome";
        boolean executionModeLocal = true;
        WebDriver driverInstance;

        try {
            switch (browser.toLowerCase()) {
                case "chrome":
                    ChromeOptions chromeOptions = new ChromeOptions();
                    chromeOptions.addArguments(
                            "--remote-allow-origins=*",
                            "--no-sandbox",
                            "--disable-dev-shm-usage",
                            "--disable-gpu",
                            "--window-size=1920,1080"
                    );

                    if (executionModeLocal) {
                        driverInstance = new ChromeDriver(chromeOptions);
                    } else {
                        driverInstance = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), chromeOptions);
                    }
                    break;

                case "edge":
                    EdgeOptions edgeOptions = new EdgeOptions();
                    if (executionModeLocal) {
                        driverInstance = new EdgeDriver(edgeOptions);
                    } else {
                        driverInstance = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), edgeOptions);
                    }
                    break;

                default:
                    throw new IllegalArgumentException("Unsupported browser: " + browser);
            }

            driverInstance.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driverInstance.manage().window().maximize();
            driverInstance.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

            driver.set(driverInstance);

        } catch (Exception e) {
            System.out.println("Error launching browser: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Browser launch failed!");
        }
    }


    public void tearDown(){
        WebDriver driverInstance = getDriver();
        if(driverInstance != null){
            driverInstance.quit();
        }
        driver.remove();
    }
}
