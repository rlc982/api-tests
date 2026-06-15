package com.testhing.api.tests.testcases;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;

import com.testhing.api.config.Config;
import com.testhing.api.pojo.TestCaseRequest;
import com.testhing.api.service.AuthService;
import com.testhing.api.service.TestCaseService;

import io.restassured.response.Response;

public class TestCaseListTest {

    private final AuthService authService = new AuthService();
    private final TestCaseService tcService = new TestCaseService();


    @Test
    @Tag("smoke")
    void list_withValidToken_returns200() {
        // Arrange — de unde iei token-ul? (metoda din AuthService de azi)

        String token = authService.tokenFor(Config.adminEmail(), Config.seedPassword());

        // Act — cheamă serviciul de test-cases cu token + planul seed
        Response response = tcService.listByPlan(token , Config.planId());

        // Assert — ce status aștepți? și poți verifica și că lista nu e goală
        assertEquals(200, response.statusCode());
        // bonus: planul seed are TC-uri → response.path("total") ar trebui > 0
    }

    @Test
    void list_withInvalidToken_returns401(){

        Response response = tcService.listByPlan("1274uhufheuifhbb", Config.planId());
        assertEquals(401, response.statusCode());
        assertEquals("Invalid token", response.path("error"));
    }



    @Test
    void list_withoutPlanIdOrComponent_returns422() {
        // token (ca în celelalte)
        String token = authService.tokenFor(Config.adminEmail(), Config.seedPassword());
        // Response din tcService.listRaw(token)
        Response response = tcService.listRaw(token);
        // assertEquals(422, ...)
        assertEquals(422, response.statusCode());
    }


    @Test
    void create_asEngineer_returns201() {

        String token = authService.tokenFor(Config.engineerEmail(), Config.seedPassword());

        TestCaseRequest body = TestCaseRequest.builder()
            .planId(Config.planId())
            .name("API test - sample case")
            .priority("medium")
            .automated(true)
            .build();


        Response response = tcService.createTestCase(token, body);
        assertEquals(201, response.statusCode());

    }   


    @Test
    void createMissingReqs_asEngineer_returns422() {

        String token = authService.tokenFor(Config.engineerEmail(), Config.seedPassword());

        TestCaseRequest body = TestCaseRequest.builder()
            .planId(Config.planId())
            .priority("medium")
            .automated(true)
            .build();


        Response response = tcService.createTestCase(token, body);
        assertEquals(422, response.statusCode());

    }   

    @Test
    void create_withNonexistentPlan_returns404() {

        String token = authService.tokenFor(Config.engineerEmail(), Config.seedPassword());

        TestCaseRequest body = TestCaseRequest.builder()
            .planId("00000000-0000-0000-0000-0000000000ff")  // format UUID valid, dar nu există → 404
            .name("API test - sample case")
            .priority("medium")
            .automated(true)
            .build();


        Response response = tcService.createTestCase(token, body);
        assertEquals(404, response.statusCode());

    }   


    /* Needs a viewer user — pending dedicated test DB (see TEST_DATABASE.md)"
    @Test
    void create_asViewer_returns403(){

        String token = authService.tokenFor(Config.viewerEmail(), Config.seedPassword());

        TestCaseRequest body = TestCaseRequest.builder()
            .planId(Config.planId())
            .name("API test - sample case")
            .priority("medium")
            .automated(true)
            .build();


        Response response = tcService.createTestCase(token, body);
        assertEquals(403, response.statusCode());


    }
    */
    
}