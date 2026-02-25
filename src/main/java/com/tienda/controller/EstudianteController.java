package com.tienda.controller;

import com.tienda.domain.Estudiante;
import com.tienda.service.CursoService;
import com.tienda.service.EstudianteService;
import jakarta.validation.Valid;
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
@RequestMapping("/estudiante")
public class EstudianteController {

    private final EstudianteService estudianteService;
    private final CursoService cursoService;
    private final MessageSource messageSource;

    public EstudianteController(EstudianteService estudianteService, CursoService cursoService, MessageSource messageSource) {
        this.estudianteService = estudianteService;
        this.cursoService = cursoService;
        this.messageSource = messageSource;
    }

    @GetMapping("/listado")
    public String listado(Model model, @RequestParam(required = false) Integer idCurso) {

        var cursos = cursoService.getCursos(true);
        model.addAttribute("cursos", cursos);

        if (idCurso != null && idCurso > 0) {
            var estudiantes = estudianteService.getEstudiantesPorCurso(idCurso);
            model.addAttribute("estudiantes", estudiantes);
            model.addAttribute("totalEstudiantes", estudiantes.size());
            model.addAttribute("idCurso", idCurso);
            return "/estudiante/listado";
        }

        var estudiantes = estudianteService.getEstudiantes(false);
        model.addAttribute("estudiantes", estudiantes);
        model.addAttribute("totalEstudiantes", estudiantes.size());
        model.addAttribute("idCurso", 0);
        return "/estudiante/listado";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid Estudiante estudiante, RedirectAttributes redirectAttributes) {

        estudianteService.save(estudiante);
        redirectAttributes.addFlashAttribute("todoOk",
                messageSource.getMessage("mensaje.actualizado", null, Locale.getDefault()));

        return "redirect:/estudiante/listado";
    }

    @PostMapping("/eliminar")
    public String eliminar(@RequestParam Integer idEstudiante, RedirectAttributes redirectAttributes) {
        String titulo = "todoOk";
        String detalle = "mensaje.eliminado";
        try {
            estudianteService.delete(idEstudiante);
        } catch (IllegalArgumentException e) {
            titulo = "error";
            detalle = "estudiante.error01";
        } catch (IllegalStateException e) {
            titulo = "error";
            detalle = "estudiante.error02";
        } catch (Exception e) {
            titulo = "error";
            detalle = "estudiante.error03";
        }
        redirectAttributes.addFlashAttribute(titulo,
                messageSource.getMessage(detalle, null, Locale.getDefault()));
        return "redirect:/estudiante/listado";
    }

    @GetMapping("/modificar/{idEstudiante}")
    public String modificar(@PathVariable("idEstudiante") Integer idEstudiante, Model model, RedirectAttributes redirectAttributes) {

        Optional<Estudiante> estudianteOpt = estudianteService.getEstudiante(idEstudiante);
        if (estudianteOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("error",
                    messageSource.getMessage("estudiante.error01", null, Locale.getDefault()));
            return "redirect:/estudiante/listado";
        }

        model.addAttribute("estudiante", estudianteOpt.get());
        var cursos = cursoService.getCursos(true);
        model.addAttribute("cursos", cursos);

        return "/estudiante/modifica";
    }
}