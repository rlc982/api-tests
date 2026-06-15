package com.testhing.api.service;

import static io.restassured.RestAssured.given;

import com.testhing.api.config.Config;
import com.testhing.api.pojo.LoginRequest;
import com.testhing.api.pojo.LoginResponse;
import com.testhing.api.spec.RequestSpec;
import com.testhing.api.spec.ResponseSpec;

import io.restassured.response.Response;

public class AuthService {
    
    

    public Response login(LoginRequest request) {
        return given(RequestSpec.requestSpec())
                .body(request)
                .when()
                .post("/api/v1/auth/login")
                .then()
                .spec(ResponseSpec.json())
                .extract()
                .response();
                
    }

    public String tokenFor(String email, String password) {
    // 1. construiește un LoginRequest din email + password (builder)
        LoginRequest request = LoginRequest.builder().email(email).password(password).build();
    // 2. cheamă login(...) → Response
        Response response = login(request); // login întoarce Response (plicul)
    // 3. extrage LoginResponse din Response
        LoginResponse body = response.as(LoginResponse.class);
    // 4. returnează token-ul
        return body.getToken();
}

    
}
