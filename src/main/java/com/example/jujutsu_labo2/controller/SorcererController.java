package com.example.jujutsu_labo2.controller;

import com.example.jujutsu_labo2.entity.Sorcerer;
import com.example.jujutsu_labo2.Repository.SorcererRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/sorcerers")
public class SorcererController {

    @Autowired
    private SorcererRepository repository;

    @PostMapping
    public Sorcerer create(@RequestBody Sorcerer sorcerer) {
        return repository.save(sorcerer);
    }

    @GetMapping
    public List<Sorcerer> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Sorcerer getById(@PathVariable UUID id) {
        return repository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Sorcerer update(@PathVariable UUID id, @RequestBody Sorcerer updated) {
        return repository.findById(id).map(sorcerer -> {
            sorcerer.setName(updated.getName());
            sorcerer.setGrade(updated.getGrade());
            sorcerer.setCursedTechnique(updated.getCursedTechnique());
            sorcerer.setSchool(updated.getSchool());
            sorcerer.setCursedEnergy(updated.getCursedEnergy());
            sorcerer.setIsActive(updated.getIsActive());
            return repository.save(sorcerer);
        }).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        repository.deleteById(id);
    }

    @GetMapping("/school/{school}")
    public List<Sorcerer> getBySchool(@PathVariable String school) {
        return repository.findBySchool(school);
    }

    @GetMapping("/grade/{grade}")
    public List<Sorcerer> getByGrade(@PathVariable String grade) {
        return repository.findByGrade(grade);
    }

    @GetMapping("/active")
    public List<Sorcerer> getActive() {
        return repository.findByIsActiveTrue();
    }
}