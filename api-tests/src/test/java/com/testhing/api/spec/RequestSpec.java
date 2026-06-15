package com.testhing.api.spec;
import com.testhing.api.config.Config;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.qameta.allure.restassured.AllureRestAssured;   // attaches request/response to the Allure report


public class RequestSpec {

    private  RequestSpec() { }   // utility class — no instances

    public static RequestSpecification requestSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(Config.baseUri())  // http://localhost:3000
                .setContentType(ContentType.JSON)
                .addFilter(new AllureRestAssured())   // logs this call into the Allure report
                .build();
    }

    public static RequestSpecification authSpec(String token){
        return new RequestSpecBuilder()
                .setBaseUri(Config.baseUri())
                .setContentType(ContentType.JSON)
                .addHeader("Authorization", "Bearer " + token)   // nume = Authorization, valoare = "Bearer " + token
                .addFilter(new AllureRestAssured())
                .build();
    }

}
