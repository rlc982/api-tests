package com.testhing.api.pojo;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data                                          // getters/setters/toString/equals
@NoArgsConstructor                             // empty constructor so Jackson can build it
@JsonIgnoreProperties(ignoreUnknown = true)    // don't crash if the API adds a field we didn't model
public class TestCaseSummary {

    private String id;
    private String code;
    private String name;
    private String status;

}
