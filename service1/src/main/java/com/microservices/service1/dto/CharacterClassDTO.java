package com.microservices.service1.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CharacterClassDTO {
    
    @JsonProperty("Name")
    private String name;
    
    @JsonProperty("Sub Classes")
    private List<CharacterClassDTO> subClasses;
    
    // Constructor without subclasses for leaf nodes
    public CharacterClassDTO(String name) {
        this.name = name;
    }
}
