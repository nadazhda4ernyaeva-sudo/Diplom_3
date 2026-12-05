package api;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import model.User;

import static io.restassured.RestAssured.given;

public class UserApiClient {
    private static final String BASE_API_URL = "https://stellarburgers.education-services.ru/";

    @Step("Создание пользователя через API")
    public ValidatableResponse register(User user) {
        return given()
                .baseUri(BASE_API_URL)
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .post("/api/auth/register")
                .then();
    }

    @Step("Удаление тестового пользователя через API")
    public void delete(String accessToken) {
        if (accessToken != null) {
            given()
                    .baseUri(BASE_API_URL)
                    .header("Authorization", accessToken)
                    .when()
                    .delete("/api/auth/user");
        }
    }
}
