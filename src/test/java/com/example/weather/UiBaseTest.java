package com.example.weather;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class UiBaseTest {
	protected static WebDriver driver;
    protected static final String BASE_URL = "https://api.openweathermap.org/data/2.5";
    protected static final String API_KEY = "3d6c0c8dd86812e9289a7704eb3c410d"; // replace with real key

    @BeforeSuite
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @AfterSuite
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }


	public static void main(String[] args) {
		

	}

}
