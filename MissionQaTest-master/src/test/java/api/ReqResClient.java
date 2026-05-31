package api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import util.LoadProp;

public class ReqResClient {

    private static final String BASE_URL =
            "https://reqres.in/api";

    public Response get(String endpoint) {

        Response response =
                RestAssured
                        .given()
                        .header("x-api-key", LoadProp.getProperty("ApiKey"))
                        .contentType(ContentType.JSON)
                        .when()
                        .get(BASE_URL + endpoint);
        return response;
    }

    public Response post(String endpoint, Object body) {

        Response response =
                RestAssured
                        .given()
                        .header("x-api-key",LoadProp.getProperty("ApiKey"))
                        .contentType(ContentType.JSON)
                        .body(body)
                        .when()
                        .post(BASE_URL + endpoint);
        return response;
    }
}