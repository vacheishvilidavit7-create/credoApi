package com.mycredo;

import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import org.testng.Assert;

import static io.restassured.RestAssured.given;

public class ApiRequest {
    private Response response;
    private ValidatableResponse validatableResponse;


    public ApiRequest apiRequest() {
        this.response = given()
                .basePath("/users")
                .when()
                .get();
        this.validatableResponse = response.then();
        return this;
    }

    public ApiRequest apiRequest(String query, String value) {
        this.response = given()
                .basePath("/users")
                .queryParam(query, value)
                .when()
                .get();
        this.validatableResponse = response.then();
        return this;
    }

    public ApiRequest then() {
        return this;
    }

    public ApiRequest statusCode(int expectedStatusCode) {
        validatableResponse.statusCode(expectedStatusCode);
        return this;
    }

    public ApiRequest andErrorMessageShouldBe(String expectedError) {
        String actualError = response.getBody().jsonPath().getString("error");
        Assert.assertEquals(actualError, expectedError,
                "Error message should match expected");
        return this;
    }
}