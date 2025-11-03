package com.microservices.service1.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name = "character_classes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CharacterClass {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false)
    private String color;
    
    @Column(name = "parent_id", nullable = false)
    private Long parentId;
}
