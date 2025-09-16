package com.example.frcurso.service;

import com.example.frcurso.entity.Curso;

import java.util.List;

public interface CursoService {
    List<Curso> findAll();
    List<Curso> findByNombre(String nombre);
    List<Curso> findByDuracion(int duracion);
    List<Curso> findByNombreAndDuracion(String nombre, int duracion);
    List<Curso> findByDuracionAndNombre(int duracion, String nombre);

}
