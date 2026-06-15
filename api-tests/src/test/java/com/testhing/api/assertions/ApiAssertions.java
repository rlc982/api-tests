package com.testhing.api.assertions;

import io.restassured.response.Response;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public final class ApiAssertions {

    private ApiAssertions() { }   // utilitar — fără instanțe (ca Config/RequestSpec)

    /** Eroare standard: status + mesajul din câmpul "error". */
    public static void assertError(Response res, int expectedStatus, String expectedMessage) {
        String error   = res.path("error");                                  // forma singular
        String message = (error != null) ? error : res.path("errors[0].msg"); // o SINGURĂ atribuire → effectively final

        assertAll(
            () -> assertEquals(expectedStatus, res.statusCode(), "status code"),
            () -> assertEquals(expectedMessage, message,         "error message")
        );
}

    /** Runner creat cu succes: 201 + body-ul așteptat (name, status, id, token). */
    public static void assertRunnerCreated(Response res, String expectedName) {
        assertAll(
            () -> assertEquals(201,          res.statusCode(),   "status code"),
            () -> assertEquals(expectedName, res.path("name"),   "name"),
            () -> assertEquals("offline",    res.path("status"), "status field"),  // default la creare
            () -> assertNotNull(             res.path("id"),     "id"),
            () -> assertNotNull(             res.path("token"),  "token")           // arătat o singură dată
        );
    }
}
