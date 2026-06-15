package com.testhing.api.spec;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.ResponseSpecification;

public class ResponseSpec {
     private ResponseSpec() { }

    /** Expect a JSON body. Status code is asserted per-test (it varies: 200/401/422). */
    public static ResponseSpecification json() {
        return new ResponseSpecBuilder()
                .expectContentType(ContentType.JSON)
                .build();
    }
}
