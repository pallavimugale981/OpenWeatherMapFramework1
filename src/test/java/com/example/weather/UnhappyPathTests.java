package com.example.weather;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UnhappyPathTests extends ApiBaseTest {

    @Test
    public void testInvalidCity() {
        Response response = WeatherApiUtils.getWeatherByCity("InvalidCityXYZ", API_KEY);

        Assert.assertEquals(response.statusCode(), 404, "Should return 404 for invalid city");
        Assert.assertTrue(response.asString().contains("city not found"), "Response should mention 'city not found'");
    }

    @Test
    public void testInvalidApiKey() {
        Response response = WeatherApiUtils.getWeatherByCity("London", "WRONG_KEY");

        Assert.assertEquals(response.statusCode(), 401, "Should return 401 for invalid API key");
        Assert.assertTrue(response.asString().contains("Invalid API key"), "Response should mention 'Invalid API key'");
    }
}	