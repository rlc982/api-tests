package com.testhing.api.pojo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.NoArgsConstructor;

@Data                                          // getters/setters/toString/equals
@NoArgsConstructor                             // empty constructor so Jackson can build it
@JsonIgnoreProperties(ignoreUnknown = true)    // don't crash if the API adds a field we didn't model
public class GetRunnersResponse {
    private String id;
    private String name;
    private String status;
    @JsonProperty("device_id")
    private String deviceId;

    @JsonProperty("daemon_version")
    private String daemonVersion;
    
    @JsonProperty("created_at")
    private String createdAt;

    private Boolean connected;
}