package com.example.jujutsu_labo2.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.UUID;

@Entity
@Table(name = "Sorcerers")
@Data
public class Sorcerer {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    private String name;
    private String grade;
    private String cursedTechnique;
    private String school;
    private Double cursedEnergy;
    private Boolean isActive;
}