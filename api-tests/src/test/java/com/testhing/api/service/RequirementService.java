package com.testhing.api.service;

import com.testhing.api.pojo.RequirementCreateRequest;
import com.testhing.api.spec.RequestSpec;
import com.testhing.api.spec.ResponseSpec;
import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertThrowsExactly;

import io.restassured.response.Response;

public class RequirementService {
    
    public Response createRequirement(String token, RequirementCreateRequest body) {
        return given(RequestSpec.authSpec(token))
                .body(body)
                .when()
                .post("/api/v1/requirements")
                .then()
                .spec(ResponseSpec.json())
                .extract()
                .response();
    }


    public Response listRequirements(String token){
        return given(RequestSpec.authSpec(token))
            .when()
            .get("/api/v1/requirements")
            .then()
            .spec(ResponseSpec.json())
            .extract()
            .response();
    }
}