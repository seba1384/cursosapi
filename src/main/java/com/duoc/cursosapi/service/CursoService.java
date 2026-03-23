package com.duoc.cursosapi.service;

import com.duoc.cursosapi.model.Curso;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CursoService {
    // lista que va a ser bd

    private List<Curso> listarCursos = new ArrayList<>();

    private String[] modalidades = {"Precencial", "Online", "Hibrido"};

    public CursoService(){
        listarCursos.add(new Curso(1, "Fullstack 1", "Marcelo" ,200));
        listarCursos.add(new Curso(2, "BSD", "German" ,120));
        listarCursos.add(new Curso(3, "IA", "Gio" ,150));
    }


    // GET
    public List<Curso> obtenerCursos(){
        return listarCursos;
    }

    // OBTENER MODALIDADES
    public String[] obtenerModalidades(){
        return modalidades;
    }

    // POST GUARDAR
    public Curso guardarCurso(Curso curso){
        listarCursos.add(curso);
        return curso;
    }

}