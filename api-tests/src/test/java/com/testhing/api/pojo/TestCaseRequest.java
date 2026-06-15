package com.testhing.api.pojo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonInclude;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TestCaseRequest {
    private String planId;
    private String name;
    private String priority;
    private Boolean automated;   // Boolean (wrapper), ca să-l poți omite la testele de validare
}  

