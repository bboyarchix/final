package com.example.frcurso.service.Impl;

import com.example.frcurso.entity.Curso;
import com.example.frcurso.repository.CursoRepository;
import com.example.frcurso.service.CursoService;


import java.util.List;

public class CursoServiceImpl implements CursoService {

    private CursoRepository cursoRepository;
    @Override
    public List<Curso> findAll() {
        return cursoRepository.findAll();
    }

    @Override
    public List<Curso> findByNombre(String nombre) {
        return cursoRepository.findAll ();
    }

    @Override
    public List<Curso> findByDuracion(int duracion) {
        return cursoRepository.findAll ();
    }

    @Override
    public List<Curso> findByNombreAndDuracion(String nombre, int duracion) {
        return cursoRepository.findAll ();
    }

    @Override
    public List<Curso> findByDuracionAndNombre(int duracion, String nombre) {
        return List.of();
    }
}
