package com.exercicios.exercicio.controllers;

import com.exercicios.exercicio.model.LivroModel;
import com.exercicios.exercicio.services.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping(path = "/livro")
public class LivroController {

    @Autowired
    LivroService livroService = new LivroService();

    @PostMapping
    public LivroModel criarLivro(@RequestBody LivroModel livroModel) {
        return livroService.criarLivro(livroModel);
    }

    @GetMapping
    public List<LivroModel> findAll(){
        return livroService.findAll();
    }

    @GetMapping("/{id}")
    public LivroModel findById(@PathVariable Long id){
        return livroService.findById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id){
        livroService.deleteById(id);
    }
}
