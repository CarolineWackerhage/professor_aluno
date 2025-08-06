package com.blusoft.escola.controllers;

import com.blusoft.escola.entities.Turma;
import com.blusoft.escola.repositories.TurmaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/turmas")
public class TurmaController {

    private final TurmaRepository turmaRepository;

    public TurmaController(TurmaRepository turmaRepository) {
        this.turmaRepository = turmaRepository;
    }

    @GetMapping
    public List<Turma> listar() {
        return turmaRepository.findAll();
    }

    @GetMapping("/{id}")
    public Turma buscar(@PathVariable Integer id) {
        return turmaRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Turma criar(@RequestBody Turma turma) {
        return turmaRepository.save(turma);
    }

    @PutMapping("/{id}")
    public Turma alterar(@PathVariable Integer id, @RequestBody Turma turma) {
        Turma existente = turmaRepository.findById(id).orElse(null);
        if (existente != null) {
            existente.setNome(turma.getNome());
            return turmaRepository.save(existente);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public Turma remover(@PathVariable Integer id) {
        Turma turma = turmaRepository.findById(id).orElse(null);
        if (turma != null) {
            turmaRepository.deleteById(id);
        }
        return turma;
    }
}