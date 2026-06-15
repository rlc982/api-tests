package com.testhing.api.config;

import java.util.EnumMap;
import java.util.Map;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.given;

/**
 * Logs seed users in once and caches their JWTs for the whole suite, so we
 * don't hit POST /auth/login (which is rate-limited to 10/15min/IP) on every
 * test. Call {@link #tokenFor(Role)} to get a Bearer token string.
 */
public final class TokenProvider {

    private static final Map<Role, String> CACHE = new EnumMap<>(Role.class);

    private TokenProvider() { }

    public static synchronized String tokenFor(Role role) {
        return CACHE.computeIfAbsent(role, TokenProvider::login);
    }

    private static String login(Role role) {
        return given()
                .baseUri(Config.baseUri())
                .contentType(ContentType.JSON)
                .body(Map.of("email", role.email(), "password", Config.seedPassword()))
            .when()
                .post("/api/v1/auth/login")
            .then()
                .statusCode(200)
                .extract()
                .path("token");
    }
}
