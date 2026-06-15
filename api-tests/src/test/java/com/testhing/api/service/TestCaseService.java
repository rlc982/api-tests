package com.testhing.api.service;
import static io.restassured.RestAssured.given;   // ← importul ăsta îți trebuie

import com.testhing.api.pojo.StatusUpdateRequest;
import com.testhing.api.pojo.TestCaseRequest;
import com.testhing.api.spec.RequestSpec;
import com.testhing.api.spec.ResponseSpec;

import io.restassured.response.Response;

public class TestCaseService {
    
    public Response listByPlan(String token, String planId) {
        return given(RequestSpec.authSpec(token))    // atașează ecusonul (token-ul) pe care îl AI deja
                .queryParam("planId", planId)         // ?planId=...
                .when()
                .get("/api/v1/test-cases")            // camera „test-cases" — NU login
                .then()
                .spec(ResponseSpec.json())
                .extract()
                .response();
    }

    public Response listRaw(String token) {
        return given(RequestSpec.authSpec(token))
                // (fără .queryParam — asta declanșează 422)
                .when()
                .get("/api/v1/test-cases")
                .then()
                .spec(ResponseSpec.json())
                .extract()
                .response();
    }

    public Response createTestCase(String token, TestCaseRequest body){
        return given(RequestSpec.authSpec(token))
                .body(body)
                .when()
                .post("/api/v1/test-cases")
                .then()
                .spec(ResponseSpec.json()) //„verifică că răspunsul respectă spec-ul json()". Iar ResponseSpec.json() e exact ce ai scris tu în stratul de spec:
                .extract()
                .response();

    }


    public Response getById(String token, String id) {
        return given(RequestSpec.authSpec(token))
                .pathParam("id", id)                  // {id} se înlocuiește cu valoarea
                .when()
                .get("/api/v1/test-cases/{id}")    
                .then()
                .spec(ResponseSpec.json())
                .extract()
                .response();
    }


    public Response updateStatus(String token, String id, StatusUpdateRequest body) {
        return given(RequestSpec.authSpec(token))
                .pathParam("id", id)
                .body(body)                                  // queryParam sau body?
                .when()
                .patch("/api/v1/test-cases/{id}/status")      // ce verb?
                .then()
                .spec(ResponseSpec.json())
                .extract()
                .response();
        }
        
}
