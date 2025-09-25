package com.example.weather;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HappyPathTests extends ApiBaseTest {

    @Test
    public void testWeatherByCity() {
        Response response = WeatherApiUtils.getWeatherByCity("London", API_KEY);

        Assert.assertEquals(response.statusCode(), 200, "Status code should be 200");
        Assert.assertEquals(response.jsonPath().getString("name"), "London", "City name should be London");
        Assert.assertNotNull(response.jsonPath().get("weather[0].description"), "Weather description should not be null");
    }

    @Test
    public void testWeatherByCoordinates() {
        Response response = WeatherApiUtils.getWeatherByCoordinates(35.0, 139.0, API_KEY);

        Assert.assertEquals(response.statusCode(), 200, "Status code should be 200");
        Assert.assertNotNull(response.jsonPath().get("main.temp"), "Temperature value should not be null");
    }
}


	