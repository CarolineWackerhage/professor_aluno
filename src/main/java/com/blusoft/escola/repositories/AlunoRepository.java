package com.blusoft.escola.repositories;

import com.blusoft.escola.entities.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;


public interface AlunoRepository extends JpaRepository<Aluno, Integer> {
}
