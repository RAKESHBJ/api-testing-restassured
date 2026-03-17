package utils;

import io.restassured.response.Response;
import specs.RequestSpec;

import static io.restassured.RestAssured.*;

public class APIUtils {

    public static Response get(String endpoint) {
        return given()
                .spec(RequestSpec.getRequestSpec())
                .log().all()
                .when()
                .get(endpoint);
    }

    public static Response post(String endpoint, Object body) {
        return given()
                .spec(RequestSpec.getRequestSpec())
                .body(body)
                .log().all()
                .when()
                .post(endpoint);
    }

    public static Response put(String endpoint, Object body) {
        return given()
                .spec(RequestSpec.getRequestSpec())
                .body(body)
                .log().all()
                .when()
                .put(endpoint);
    }

    public static Response delete(String endpoint) {
        return given()
                .spec(RequestSpec.getRequestSpec())
                .log().all()
                .when()
                .delete(endpoint);
    }
}