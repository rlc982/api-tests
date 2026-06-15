package com.testhing.api.tests.auth;
import com.testhing.api.config.Config;
import com.testhing.api.pojo.LoginRequest;
import com.testhing.api.pojo.LoginResponse;
import com.testhing.api.service.AuthService;

import io.restassured.response.Response;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static org.junit.jupiter.api.Assertions.*;

import java.util.stream.Stream;

public class LoginTest {
    
        private final AuthService authService = new AuthService();

        @Test
        @Tag("smoke")
        public void testSuccessfulLogin() {
                // Arrange //// 1. build the LoginRequest with the builder
                LoginRequest request = LoginRequest.builder().email(Config.adminEmail()).password(Config.seedPassword()).build();
                // Act — keep the raw Response (envelope: has the status code)
                Response response = authService.login(request);

                // Assert status FROM the Response
                assertEquals(200, response.statusCode());      // statusCode() is a method → needs ()

                // Now open the envelope → the body POJO, and assert its fields
                LoginResponse body = response.as(LoginResponse.class);
                assertNotNull(body.getToken());
                assertEquals("admin", body.getUser().getRole());   // you used adminEmail → role is "admin"
                        
                
 }

        @Test
        public void login_wrongPassword_returns401(){

                LoginRequest request = LoginRequest.builder().email(Config.adminEmail()).password("123jbkjbkjbkbkjbk").build();
                Response response = authService.login(request);
                 // Assert status FROM the Response
                assertEquals(401, response.statusCode());      // statusCode() is a method → needs ()
        }


        @Test
        public void login_wrongEmail_returns401(){

                LoginRequest request = LoginRequest.builder().email("ghost@aurora.example").password(Config.seedPassword()).build();
                Response response = authService.login(request);
                 // Assert status FROM the Response
                assertEquals(401, response.statusCode());      // statusCode() is a method → needs ()
        }



        @ParameterizedTest(name = "{1} -> 422")
        @MethodSource("invalidLogins")
        void login_invalidBody_returns422(LoginRequest body, String description) {
        Response response = authService.login(body);
        assertEquals(422, response.statusCode());
        }
        static Stream<Arguments> invalidLogins() {
        return Stream.of(
                Arguments.of(LoginRequest.builder().email(Config.adminEmail()).build(),                            "missing password"),
                Arguments.of(LoginRequest.builder().password(Config.seedPassword()).build(),                       "missing email"),
                Arguments.of(LoginRequest.builder().email(Config.adminEmail()).password("short").build(),          "password too short"),
                Arguments.of(LoginRequest.builder().email("not-an-email").password(Config.seedPassword()).build(), "invalid email format"),
                Arguments.of(LoginRequest.builder().email(null).password(null).build(), "missing password and email")
        );
        }
}
                    
