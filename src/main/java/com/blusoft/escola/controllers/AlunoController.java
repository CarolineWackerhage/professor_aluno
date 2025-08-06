package com.blusoft.escola.controllers;


import com.blusoft.escola.entities.Aluno;
import com.blusoft.escola.repositories.AlunoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
    @RequestMapping("/alunos")
    public class AlunoController {

        private final AlunoRepository alunoRepository;

        public AlunoController(AlunoRepository alunoRepository) {
            this.alunoRepository = alunoRepository;
        }

        @GetMapping
        public List<Aluno> listar() {
            return alunoRepository.findAll();
        }

        @GetMapping("/{id}")
        public Aluno buscar(
                @PathVariable Integer id) {
            return alunoRepository.findById(id).get();
        }

        @PostMapping
        public Aluno criar(
                @RequestBody Aluno aluno
        ){
            return alunoRepository.save(aluno);
        }

        @PutMapping("/{idAluno}")
        public Aluno alterar(
                @PathVariable Integer id,
                @RequestBody Aluno alterar
        ){
            Aluno aluno = alunoRepository.findById(id).get();
            aluno.setNome(alterar.getNome());
            aluno.setTurmaId(alterar.getTurmaId());

            return alunoRepository.save(aluno);

        }

        @DeleteMapping("/{idAluno}")
        public Aluno remover(
                @PathVariable Integer id
        ){
            Aluno aluno = alunoRepository.findById(id).get();
              alunoRepository.deleteById(id);

            return aluno;
        }
    }

