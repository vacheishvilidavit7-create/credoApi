package com.mycredo.userApi;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeSuite;


public class BaseTest {
    @BeforeSuite
    public void beforeSuite() {
        RestAssured.baseURI = "http://localhost:8080";
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();


    }

}
