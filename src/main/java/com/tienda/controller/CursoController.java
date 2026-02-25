package com.tienda.controller;

import com.tienda.domain.Curso;
import com.tienda.service.CursoService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/curso")
public class CursoController {

    private final CursoService cursoService;
    private final MessageSource messageSource;

    public CursoController(CursoService cursoService, MessageSource messageSource) {
        this.cursoService = cursoService;
        this.messageSource = messageSource;
    }

    private List<String> getImagenesDisponibles() {
        return List.of(
                "/img/Java-Logo.png",
                "/img/basededatos.png",
                "/img/equipo-de-computadora.png",
                "/img/lunes.jpg",
                "/img/programming-courses.jpg"
        );
    }

    @GetMapping("/listado")
    public String inicio(Model model) {
        var cursos = cursoService.getCursos(false);
        model.addAttribute("cursos", cursos);
        model.addAttribute("totalCursos", cursos.size());

      
        model.addAttribute("curso", new Curso());
        model.addAttribute("imagenes", getImagenesDisponibles());

        return "/curso/listado";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid Curso curso, RedirectAttributes redirectAttributes) {
        cursoService.save(curso);
        redirectAttributes.addFlashAttribute("todoOk",
                messageSource.getMessage("mensaje.actualizado", null, Locale.getDefault()));
        return "redirect:/curso/listado";
    }

    @PostMapping("/eliminar")
    public String eliminar(@RequestParam Integer idCurso, RedirectAttributes redirectAttributes) {
        String titulo = "todoOk";
        String detalle = "mensaje.eliminado";
        try {
            cursoService.delete(idCurso);
        } catch (IllegalArgumentException e) {
            titulo = "error";
            detalle = "curso.error01";
        } catch (IllegalStateException e) {
            titulo = "error";
            detalle = "curso.error02";
        } catch (Exception e) {
            titulo = "error";
            detalle = "curso.error03";
        }
        redirectAttributes.addFlashAttribute(titulo,
                messageSource.getMessage(detalle, null, Locale.getDefault()));
        return "redirect:/curso/listado";
    }

    @GetMapping("/modificar/{idCurso}")
    public String modificar(@PathVariable("idCurso") Integer idCurso, Model model, RedirectAttributes redirectAttributes) {
        Optional<Curso> cursoOpt = cursoService.getCurso(idCurso);
        if (cursoOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("error",
                    messageSource.getMessage("curso.error01", null, Locale.getDefault()));
            return "redirect:/curso/listado";
        }

        model.addAttribute("curso", cursoOpt.get());
        model.addAttribute("imagenes", getImagenesDisponibles());

        return "/curso/modifica";
    }
}