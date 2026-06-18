package com.mission.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import java.util.Map;

public class UserApiClient {
    private static final String BASE_URL = "https://reqres.in/api";

    private RequestSpecification getRequestSpec() {
        return RestAssured.given()
                .baseUri(BASE_URL)
                .contentType("application/json");
    }

    public Response getUsers(int page) {
        return getRequestSpec()
                .queryParam("page", page)
                .get("/users");
    }

    public Response createUser(Map<String, String> userDetails) {
        return getRequestSpec()
                .body(userDetails)
                .post("/users");
    }
}