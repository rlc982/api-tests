package com.testhing.api.service;
import static io.restassured.RestAssured.given;

import com.testhing.api.pojo.RunnerCreateRequest;
import com.testhing.api.pojo.RunnerResponse;
import com.testhing.api.pojo.TriggerRequest;
import com.testhing.api.spec.RequestSpec;
import com.testhing.api.spec.ResponseSpec;

import io.restassured.response.Response;

public class RunnerService {
    

    public Response createRunner(RunnerCreateRequest body,String token){
        return given(RequestSpec.authSpec(token))    // atașează ecusonul (token-ul) pe care îl AI deja
                .body(body)
                .when()
                .post("/api/v1/runners")
                .then()
                .extract()
                .response();
                

    }

    public Response listRunners(String token) {
        return given(RequestSpec.authSpec(token))
                .when()
                .get("/api/v1/runners")          // §3.9: GET / relativ la /api/v1/runners → ?
                .then()
                .spec(ResponseSpec.json())
                .extract()
                .response();
        }

    public Response deleteRunner(String token, String id) {
        return given(RequestSpec.authSpec(token))
                .pathParam("id", id)               // ← înlocuiește {id}
                .when()
                .delete("/api/v1/runners/{id}")    // ← DELETE, nu GET
                .then()
                .spec(ResponseSpec.json())
                .extract()
                .response();
    }


    public Response triggerRun(String token, String id, TriggerRequest body) {

        return given(RequestSpec.authSpec(token))
               .pathParam("id",id)
               .body(body)
               .when()
               .post("/api/v1/runners/{id}/trigger")
               .then()
               .spec(ResponseSpec.json())
               .extract()
               .response();


    }




}
