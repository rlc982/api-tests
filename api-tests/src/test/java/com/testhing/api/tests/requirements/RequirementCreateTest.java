package com.testhing.api.tests.requirements;

import static io.restassured.RestAssured.certificate;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.testhing.api.assertions.ApiAssertions;
import com.testhing.api.config.Config;
import com.testhing.api.pojo.RequirementCreateRequest;
import com.testhing.api.service.AuthService;
import com.testhing.api.service.RequirementService;
import com.testhing.api.service.TestCaseService;

import io.restassured.response.Response;

public class RequirementCreateTest {

     
    private static AuthService authService = new AuthService();
    private static String engineerToken;
    private static String managerToken;

    private final TestCaseService tcService = new TestCaseService();
    private final RequirementService requirementService = new RequirementService();


    @BeforeAll
    static void setup() {
        engineerToken = authService.tokenFor(Config.engineerEmail(), Config.seedPassword());  // engineer:
        managerToken = authService.tokenFor(Config.managerEmail(), Config.seedPassword());  // manager: poate citi + update + delete 
        }

    
    @Test
    void createRequirement_validData_returns201() {

        String code = "REQ-" + System.nanoTime();   // în interiorul fiecărui test

        RequirementCreateRequest body = RequirementCreateRequest.builder()
                .code(code)
                .title("api requirement")
                .description("requirement created via API test")
                .riskLevel("high")
                .build();

        requirementService.createRequirement(managerToken, body)
                .then()
                .statusCode(201);

 
}

    @Test
    public void createRequirement_missingData_returns422(){

        String code = "REQ-" + System.nanoTime();   // în interiorul fiecărui test

        RequirementCreateRequest body = RequirementCreateRequest.builder()
            .code(code)
            .title("Api reqs")
            .build();


        requirementService.createRequirement(managerToken, body)
                .then()
                .statusCode(422);
        
    

    }

    @Test
    void createRequirement_duplicateCode_returns409(){


        String code = "REQ-" + System.nanoTime();   // în interiorul fiecărui test

        RequirementCreateRequest firstbody = RequirementCreateRequest.builder()
                .code(code)
                .title("api requirement")
                .description("requirement created via API test")
                .riskLevel("high")
                .build();
        // Arrange — primul create TREBUIE să reușească (confirmă setup-ul)
        requirementService.createRequirement(managerToken, firstbody).then().statusCode(201);
       

        RequirementCreateRequest secondbody = RequirementCreateRequest.builder()
                .code(code)
                .title("api requirement")
                .description("requirement created via API test")
                .riskLevel("high")
                .build();

        Response res = requirementService.createRequirement(managerToken, secondbody);
        ApiAssertions.assertError(res, 409, "Requirement code already exists");

    }


}