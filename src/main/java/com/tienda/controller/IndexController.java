package com.tienda.controller;

import com.tienda.service.CursoService;
import com.tienda.service.EstudianteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {

    private final EstudianteService estudianteService;
    private final CursoService cursoService;

    public IndexController(EstudianteService estudianteService, CursoService cursoService) {
        this.estudianteService = estudianteService;
        this.cursoService = cursoService;
    }

    @GetMapping("/")
    public String cargarPaginaInicio(Model model) {
        var estudiantes = estudianteService.getEstudiantes(false);
        model.addAttribute("estudiantes", estudiantes);

        var cursos = cursoService.getCursos(false);
        model.addAttribute("cursos", cursos);

        return "/index";
    }
}