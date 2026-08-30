package client;

import config.Config;
import io.qameta.allure.Step;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.response.Response;
import model.User;
import model.UserResponse;

import static io.restassured.RestAssured.given;

public class UserApiClient {
    private static final RestAssuredConfig config = RestAssuredConfig.config()
            .httpClient(HttpClientConfig.httpClientConfig()
                    .setParam("http.connection.timeout", 15000)
                    .setParam("http.socket.timeout", 15000)
                    .setParam("http.connection-manager.timeout", 15000));

    @Step("Create user via API")
    public String createAndGetToken(User user) {
        try {
            System.out.println("Creating user via API: " + user.getEmail());
            System.out.println("API URL: " + Config.API_CREATE_USER);

            Response response = given()
                    .config(config)
                    .header("Content-type", "application/json")
                    .body(user)
                    .when()
                    .post(Config.API_CREATE_USER);

            System.out.println("Response status: " + response.getStatusCode());
            System.out.println("Response body: " + response.getBody().asString());

            if (response.getStatusCode() == 200) {
                UserResponse userResponse = response.as(UserResponse.class);
                String token = userResponse.getAccessToken();
                System.out.println("Token received: " + (token != null ? "YES" : "NO"));
                return token;
            } else {
                System.err.println("Failed to create user. Status: " + response.getStatusCode());
                return null;
            }
        } catch (Exception e) {
            System.err.println("Error creating user: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    @Step("Delete user via API")
    public void deleteUser(String accessToken) {
        try {
            if (accessToken != null && !accessToken.isEmpty()) {
                System.out.println("Deleting user with token: " + accessToken.substring(0, Math.min(20, accessToken.length())) + "...");

                Response response = given()
                        .config(config)
                        .header("Authorization", accessToken)
                        .when()
                        .delete(Config.API_DELETE_USER);

                System.out.println("Delete response status: " + response.getStatusCode());
            }
        } catch (Exception e) {
            System.err.println("Error deleting user: " + e.getMessage());
        }
    }
}