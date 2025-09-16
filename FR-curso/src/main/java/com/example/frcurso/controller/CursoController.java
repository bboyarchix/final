package com.example.frcurso.controller;

import com.example.frcurso.entity.Curso;
import com.example.frcurso.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping
public class CursoController {
    @Autowired
    private CursoRepository cursoRepository;

    @GetMapping
    public List<Curso> findAll() {
        return cursoRepository.findAll();

    }
     @GetMapping
    public Optional<Curso> findById(@RequestParam int id) {
        return cursoRepository.findById(id);
     }
     @PostMapping
    public Curso save(@RequestBody Curso curso) {
        return cursoRepository.save(curso);
     }
     @PutMapping
    public Curso update(@RequestBody Curso curso) {
        return cursoRepository.save(curso);
     }
     @DeleteMapping
    public void deleteById(@RequestParam int id) {
        cursoRepository.deleteById(id);

    }
}
