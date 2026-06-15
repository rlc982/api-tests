package com.testhing.api.tests.runners;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.AfterEach;   // sus
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

import com.testhing.api.config.Config;
import com.testhing.api.pojo.GetRunnersResponse;
import com.testhing.api.pojo.RunnerCreateRequest;
import com.testhing.api.pojo.TriggerRequest;
import com.testhing.api.service.AuthService;
import com.testhing.api.service.RunnerService;
import com.testhing.api.assertions.ApiAssertions;

import io.restassured.response.Response;

public class RunnersTest {

    private static final AuthService authService = new AuthService();   // static — folosit de @BeforeAll
    private static String adminToken;                                   // cache: login o dată, refolosit
    // private static String engineerToken;   // de-comentat când un test de aici cere rolul engineer
    private final RunnerService rnrService = new RunnerService();        // instance — folosit doar în @Test
    private final List<String> createdRunnerIds = new ArrayList<>();   

    @BeforeAll
    static void setup() {
        // login O DATĂ pentru toată clasa → token-ul de admin cached în câmpul static
        adminToken = authService.tokenFor(Config.adminEmail(), Config.seedPassword());
        // engineerToken = authService.tokenFor(Config.engineerEmail(), Config.seedPassword()); // vezi câmpul comentat de mai sus
    }


    @AfterEach
    void cleanup() {
        for (String id : createdRunnerIds) {
            rnrService.deleteRunner(adminToken, id);
        }
    }


    @Test
    @Tag("smoke")
    void testCreateRunner_statusCode201() {
        RunnerCreateRequest body = RunnerCreateRequest.builder()
            .name("device runner")
            .build();
        Response response = rnrService.createRunner(body, adminToken);
        String id = response.path("id");
        createdRunnerIds.add(id);
        ApiAssertions.assertRunnerCreated(response, "device runner");
    }

    @Test
    void createRunner_responseMatchesSchema() {
        RunnerCreateRequest body = RunnerCreateRequest.builder().name("schema runner").build();

        Response response = rnrService.createRunner(body, adminToken);

        String id = response.path("id");
        createdRunnerIds.add(id);

        response.then().assertThat()
                .body(matchesJsonSchemaInClasspath("schemas/runner-create.json"));
    }

    @Test
    @Tag("smoke")
    void listRunners_withValidToken_returns200() {
        Response response = rnrService.listRunners(adminToken);
        assertEquals(200, response.statusCode());

        // răspunsul e un array de runneri → îl iau ca array de POJO
        GetRunnersResponse[] runners = response.as(GetRunnersResponse[].class);
        assertTrue(runners.length > 0);   // am creat runneri mai devreme
    }

    @Test
    void deleteRunner_removesItFromList() {
        // Arrange — creezi un runner, iei id-ul (variabilă locală)
        String id = rnrService.createRunner(
                RunnerCreateRequest.builder().name("to-delete").build(), adminToken).path("id");

        // Act — îl ștergi
        Response deleteResp = rnrService.deleteRunner(adminToken, id);

        // Assert — 200 + a dispărut din listă
        assertEquals(200, deleteResp.statusCode());
        GetRunnersResponse[] runners = rnrService.listRunners(adminToken).as(GetRunnersResponse[].class);
        boolean stillThere = java.util.Arrays.stream(runners).anyMatch(r -> id.equals(r.getId()));
        assertFalse(stillThere);
    }

    @Test
    void trigger_offlineRunner_returns409() {
        // creezi un runner → iei id-ul (e offline, n-are daemon)
        String id = rnrService.createRunner(
                RunnerCreateRequest.builder().name("offline-runner").build(), adminToken)
                .path("id");
        
        createdRunnerIds.add(id);   // ← lipsește

        TriggerRequest body = TriggerRequest.builder().branch("governor/v520").component("governor").build();

        Response response = rnrService.triggerRun(adminToken, id, body);

        ApiAssertions.assertError(response, 409, "Runner is offline");
    }

    @Test
    void trigger_inexistentRunner_returns404() {
        String id = "00000000-0000-0000-0000-0000000000ff";   // format UUID valid → trece validarea → 404

        TriggerRequest body = TriggerRequest.builder().branch("governor/v520").component("governor").build();

        Response response = rnrService.triggerRun(adminToken, id, body);

        assertEquals(404, response.statusCode());
    }

    @Test
    void trigger_bodyInvalid_idvalid_returns422() {
        // TriggerRequest gol → fără branch/component → 422 (validare, înainte de lookup)
        String id = rnrService.createRunner(
                RunnerCreateRequest.builder().name("offline-runner").build(), adminToken)
                .path("id");

        createdRunnerIds.add(id);

        TriggerRequest body = TriggerRequest.builder().build();
        Response response = rnrService.triggerRun(adminToken, id, body);

        assertEquals(422, response.statusCode());
    }


  
}
