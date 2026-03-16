package com.exercicios.exercicio.services;

import com.exercicios.exercicio.model.LivroModel;
import com.exercicios.exercicio.repositories.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {

    @Autowired
    private LivroRepository livroRepository;

    public List<LivroModel> findAll() {
        return livroRepository.findAll();
    }

    public LivroModel criarLivro(LivroModel livro) {
        return livroRepository.save(livro);
    }

    public LivroModel findById(Long id) {
        return livroRepository.findById(id).orElse(null);
    }

    public void deleteById(Long id) {
        livroRepository.deleteById(id);
    }

    public LivroModel updateLivro(Long id, LivroModel livro) {
        LivroModel livroAtt  = livroRepository.findById(id).orElse(null);
        livroAtt = livroRepository.save(livroAtt);
        return livroRepository.save(livroAtt);
    }
}
