package com.blusoft.escola.controllers;

import com.blusoft.escola.entities.Professor;
import com.blusoft.escola.repositories.ProfessorRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/professores")
public class ProfessorController {

    private final ProfessorRepository professorRepository;

    public ProfessorController(ProfessorRepository professorRepository) {
        this.professorRepository = professorRepository;
    }

    @GetMapping
    public List<Professor> listar() {
        return professorRepository.findAll();
    }

    @GetMapping("/{id}")
    public Professor buscar(@PathVariable Integer id) {
        return professorRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Professor criar(@RequestBody Professor professor) {
        return professorRepository.save(professor);
    }

    @PutMapping("/{id}")
    public Professor alterar(@PathVariable Integer id, @RequestBody Professor professor) {
        Professor existente = professorRepository.findById(id).orElse(null);
        if (existente != null) {
            existente.setNome(professor.getNome());
            return professorRepository.save(existente);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public Professor remover(@PathVariable Integer id) {
        Professor professor = professorRepository.findById(id).orElse(null);
        if (professor != null) {
            professorRepository.deleteById(id);
        }
        return professor;
    }
}