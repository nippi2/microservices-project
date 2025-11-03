package com.microservices.service1.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NameRequest {
    
    @NotBlank(message = "Name is required")
    @JsonProperty("Name")
    private String name;
    
    @NotBlank(message = "Surname is required")
    @JsonProperty("Surname")
    private String surname;
}
