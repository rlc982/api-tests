package com.testhing.api.pojo;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.NoArgsConstructor;

@Data                                          // getters/setters/toString/equals
@NoArgsConstructor                             // empty constructor so Jackson can build it
@JsonIgnoreProperties(ignoreUnknown = true)    // don't crash if the API adds a field we didn't model
public class LoginResponse {
    private String token;
    private User user;
}
