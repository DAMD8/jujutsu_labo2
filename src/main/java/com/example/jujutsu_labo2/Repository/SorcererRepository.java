package com.example.jujutsu_labo2.Repository;

import com.example.jujutsu_labo2.entity.Sorcerer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;

public interface SorcererRepository extends JpaRepository<Sorcerer, UUID> {
    List<Sorcerer> findBySchool(String school);
    List<Sorcerer> findByGrade(String grade);
    List<Sorcerer> findByIsActiveTrue();
}