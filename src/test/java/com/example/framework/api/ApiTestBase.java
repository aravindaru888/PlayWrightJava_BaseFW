package com.example.framework.api;

import com.example.framework.utils.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;

public class ApiTestBase {

    @BeforeClass(alwaysRun = true)
    public void setupApi() {
        String baseUri = ConfigReader.getOrDefault("api.baseUri", "");
        if (!baseUri.isEmpty()) {
            RestAssured.baseURI = baseUri;
        }
    }

    protected RequestSpecification givenSpec() {
        return RestAssured.given().contentType("application/json");
    }
}