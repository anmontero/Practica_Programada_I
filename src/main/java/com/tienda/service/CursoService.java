package com.tienda.service;

import com.tienda.domain.Curso;
import com.tienda.repository.CursoRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CursoService {

    private final CursoRepository cursoRepository;

    public CursoService(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    @Transactional(readOnly = true)
    public List<Curso> getCursos(boolean activo) {
        if (activo) {
            return cursoRepository.findByActivoTrue();
        }
        return cursoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Curso> getCurso(Integer idCurso) {
        return cursoRepository.findById(idCurso);
    }

    @Transactional
    public void save(Curso curso) {
        cursoRepository.save(curso);
    }

    @Transactional
    public void delete(Integer idCurso) {
        if (!cursoRepository.existsById(idCurso)) {
            throw new IllegalArgumentException("El curso con ID " + idCurso + " no existe");
        }
        try {
            cursoRepository.deleteById(idCurso);
        } catch (DataIntegrityViolationException e) {
            throw new IllegalStateException("No se puede eliminar el curso, tiene datos asociados", e);
        }
    }
}