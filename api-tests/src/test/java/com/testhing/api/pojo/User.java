package com.testhing.api.pojo;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class User {
    private String id;      // UUID string, e.g. "00000000-...-000000000003"  (NOT int!)
    private String name;
    private String email;
    private String role;    // "admin" | "manager" | "engineer" | "viewer"
}