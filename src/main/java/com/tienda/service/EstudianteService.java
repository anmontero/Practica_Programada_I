package com.tienda.service;

import com.tienda.domain.Estudiante;
import com.tienda.repository.EstudianteRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EstudianteService {

    private final EstudianteRepository estudianteRepository;

    public EstudianteService(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    @Transactional(readOnly = true)
    public List<Estudiante> getEstudiantes(boolean activo) {
        return estudianteRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Estudiante> getEstudiantesPorCurso(Integer idCurso) {
        return estudianteRepository.findByCursoIdCurso(idCurso);
    }

    @Transactional(readOnly = true)
    public Optional<Estudiante> getEstudiante(Integer idEstudiante) {
        return estudianteRepository.findById(idEstudiante);
    }

    @Transactional
    public void save(Estudiante estudiante) {
        estudianteRepository.save(estudiante);
    }

    @Transactional
    public void delete(Integer idEstudiante) {
        if (!estudianteRepository.existsById(idEstudiante)) {
            throw new IllegalArgumentException("El estudiante con ID " + idEstudiante + " no existe.");
        }
        try {
            estudianteRepository.deleteById(idEstudiante);
        } catch (DataIntegrityViolationException e) {
            throw new IllegalStateException("No se puede eliminar el estudiante. Tiene datos asociados.", e);
        }
    }
}