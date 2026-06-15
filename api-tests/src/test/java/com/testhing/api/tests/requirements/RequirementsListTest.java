package com.testhing.api.tests.requirements;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.testhing.api.config.Config;
import com.testhing.api.pojo.RequirementCreateRequest;
import com.testhing.api.pojo.RequirementResponse;
import com.testhing.api.pojo.RunnerCreateRequest;
import com.testhing.api.service.AuthService;
import com.testhing.api.service.RequirementService;
import com.testhing.api.service.TestCaseService;

import io.restassured.response.Response;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.DynamicTest.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RequirementsListTest {
    
    private final RequirementService reqSrv = new RequirementService();
    private static AuthService authService = new AuthService();
    private static String engineerToken;
    private static String managerToken;



    @BeforeAll
    static void setup() {
        engineerToken = authService.tokenFor(Config.engineerEmail(), Config.seedPassword());  // engineer:
        managerToken = authService.tokenFor(Config.managerEmail(), Config.seedPassword());  // manager: poate citi + update + delete 
        }


    @Test
    void listRequirements_containsCreatedRequirement(){
        //creez requirementul si asert cod 201 ca s a creat
        String code = "REQ-" + System.nanoTime();          // unic + trece regex; îl rețin pt assert-ul cu stream
        RequirementCreateRequest body = RequirementCreateRequest.builder().code(code).title("api list test requirement").description("created for the list test").riskLevel("high").build();
        reqSrv.createRequirement(managerToken, body).then().statusCode(201);

        RequirementResponse[] requirements = reqSrv.listRequirements(managerToken).as(RequirementResponse[].class);

        boolean found = Arrays.stream(requirements).anyMatch(r -> code.equals(r.getCode()));  // ← calculează boolean-ul și-l ARUNCĂ
        /*

        Arrays.stream(requirements) — pornești banda peste elemente;
        .anyMatch(r -> ...) — r = un RequirementResponse; întrebi „are r code-ul meu?";
        compari cu code.equals(r.getCode()) (.equals, nu == — Q7).

         */
        assertTrue(found);



    }


    @Test
    void listRequirements_codesContainCreatedCode(){

         //creez requirementul si asert cod 201 ca s a creat
        String code = "REQ-" + System.nanoTime();          // unic + trece regex; îl rețin pt assert-ul cu stream
        RequirementCreateRequest body = RequirementCreateRequest.builder().code(code).title("api list test requirement").description("created for the list test").riskLevel("high").build();
        reqSrv.createRequirement(managerToken, body).then().statusCode(201);

        RequirementResponse[] requirements = reqSrv.listRequirements(managerToken).as(RequirementResponse[].class);

        List<String> codes = Arrays.stream(requirements)
                .map(r -> r.getCode())                       // transformă fiecare requirement → code-ul lui
                .collect(Collectors.toList());  // adună code-urile într-o List<String>

        assertTrue(codes.contains(code));       // lista conține codul creat?
            }
    

    @Test
    void listRequirements_allCodesMatchFormat() {
        // Act — listez requirements și le deserializez în array de POJO (generics: as(X[].class))
        RequirementResponse[] requirements =
                reqSrv.listRequirements(managerToken).as(RequirementResponse[].class);

        // Assert — TOATE codurile respectă formatul documentat ^[A-Z]+-[A-Z0-9-]+$
        boolean allValid = Arrays.stream(requirements)              // banda peste requirements
                .allMatch(r -> r.getCode().matches("^[A-Z]+-[A-Z0-9-]+$"));  // fiecare cod se potrivește pe regex?
        assertTrue(allValid);                                       // dacă măcar unul nu se potrivește → allMatch=false → pică
    }


}
