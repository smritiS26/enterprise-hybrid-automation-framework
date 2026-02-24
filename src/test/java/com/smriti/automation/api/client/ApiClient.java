package com.smriti.automation.api.client;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class ApiClient {

    public static RequestSpecification request() {
        return RestAssured.given()
                .contentType("application/json");
    }
}