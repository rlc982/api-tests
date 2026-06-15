package com.testhing.api.tests.testcases;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.testhing.api.config.Config;
import com.testhing.api.pojo.StatusUpdateRequest;
import com.testhing.api.pojo.TestCaseRequest;
import com.testhing.api.service.AuthService;
import com.testhing.api.service.TestCaseService;

import io.restassured.response.Response;

public class TestCaseDetailTest {
    
    private static AuthService authService = new AuthService();
    private static String token;

    private final TestCaseService tcService = new TestCaseService();


    @BeforeAll
    static void setup() {
        token = authService.tokenFor(Config.engineerEmail(), Config.seedPassword());  // engineer: poate citi + update
    }

    @Test
    void getById_existing_returns200(){


    // Arrange — creezi un TC, iei id-ul (variabilă LOCALĂ, din răspuns)
        TestCaseRequest body = TestCaseRequest.builder()
                .planId(Config.planId())
                .name("api detail test")
                .priority("medium")
                .automated(true)
                .build();
        Response createdTestCaseResponse = tcService.createTestCase(token, body);

        String id = createdTestCaseResponse.path("id");


        Response resp = tcService.getById(token,id);
        assertEquals(200, resp.statusCode());
        assertNotNull(resp.path("code"));   // TC-ul are un cod auto-generat

    }


    @Test
    void getById_nonexistent_returns404(){

        String id = "00000000-0000-0000-0000-0000000000ff";  // format valid (8-4-4-4-12 hex), dar nu există

        Response getTcByIdResponse = tcService.getById(token, id);
        assertEquals(404, getTcByIdResponse.statusCode());



    }

    @Test
    void updateStatus_existing_returns200()
    {

        // Arrange — creezi un TC, iei id-ul (variabilă LOCALĂ, din răspuns)
        TestCaseRequest body = TestCaseRequest.builder()
                .planId(Config.planId())
                .name("api detail test")
                .priority("medium")
                .automated(true)
                .build();

        Response createdTestCaseResponse = tcService.createTestCase(token, body); //raspuns de la create test case
        String idCreatedTestCase = createdTestCaseResponse.path("id"); //din raspuns iau idul creat ca sa pot sa fac update pe el

        StatusUpdateRequest bodyUpdateRequest = StatusUpdateRequest.builder().status("passed").build(); //creez request pentru update call

        Response updatedResponse = tcService.updateStatus(token, idCreatedTestCase, bodyUpdateRequest);

        assertEquals(200, updatedResponse.statusCode());


    }


}
