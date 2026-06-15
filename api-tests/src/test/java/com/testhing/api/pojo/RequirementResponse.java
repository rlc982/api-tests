package com.testhing.api.pojo;
import lombok.Data;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.NoArgsConstructor;

@Data                                          // getters/setters/toString/equals
@NoArgsConstructor                             // empty constructor so Jackson can build it
@JsonIgnoreProperties(ignoreUnknown = true)    // don't crash if the API adds a field we didn't model
public class RequirementResponse {

    private String id;
    private String code;
    private String title;
    private String description;

    @JsonProperty("risk_level")
    private String riskLevel;
    @JsonProperty("test_cases")
    private List<TestCaseSummary> testCases;   // o LISTĂ de elemente TestCaseSummary

    
}
