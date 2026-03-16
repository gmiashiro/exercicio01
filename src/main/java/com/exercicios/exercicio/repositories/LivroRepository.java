package com.exercicios.exercicio.repositories;

import com.exercicios.exercicio.model.LivroModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<LivroModel, Long> {
}
