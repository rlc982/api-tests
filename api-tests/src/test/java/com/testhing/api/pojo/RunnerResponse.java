package com.testhing.api.pojo;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.NoArgsConstructor;

@Data                                          // getters/setters/toString/equals
@NoArgsConstructor                             // empty constructor so Jackson can build it
@JsonIgnoreProperties(ignoreUnknown = true)    // don't crash if the API adds a field we didn't model
public class RunnerResponse {

    private String id;   // UUID, nu int
    private String namel;
    private String status;
    @JsonProperty("created_at")   // JSON snake_case → câmp Java camelCase
    private String createdAt;
    private String token;
}
