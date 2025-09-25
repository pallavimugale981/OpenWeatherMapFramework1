package com.example.weather;

import org.testng.Assert;
import org.testng.annotations.Test;

public class UiSmokeTest extends UiBaseTest {

    @Test
    public void testOpenWeatherHomePage() {
        driver.get("https://openweathermap.org/");
        String title = driver.getTitle();

        System.out.println("Page Title: " + title);
        Assert.assertTrue(title.contains("OpenWeather"), "Page title should contain 'OpenWeather'");
    }
}

	