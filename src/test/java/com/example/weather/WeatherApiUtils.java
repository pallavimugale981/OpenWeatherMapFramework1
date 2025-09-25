package com.example.weather;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class WeatherApiUtils {

	private static final String BASE_URL = "https://api.openweathermap.org/data/2.5/weather";

    public static Response getWeatherByCity(String city, String apiKey) {
        return RestAssured.given()
                .queryParam("q", city)
                .queryParam("appid", apiKey)
                .when()
                .get(BASE_URL)
                .then()
                .extract()
                .response();
    }

    public static Response getWeatherByCoordinates(double lat, double lon, String apiKey) {
        return RestAssured.given()
                .queryParam("lat", lat)
                .queryParam("lon", lon)
                .queryParam("appid", apiKey)
                .when()
                .get(BASE_URL)
                .then()
                .extract()
                .response();
    }
}