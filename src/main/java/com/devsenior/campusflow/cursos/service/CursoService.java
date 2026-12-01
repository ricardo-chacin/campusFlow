package com.devsenior.campusflow.cursos.service;

import java.util.List;
import java.util.stream.Collectors;
import com.devsenior.campusflow.common.exception.ResourceNotFoundException;
import com.devsenior.campusflow.cursos.dto.CrearCursoRequest;
import com.devsenior.campusflow.cursos.dto.CursoResponse;
import com.devsenior.campusflow.cursos.mapper.CursoMapper;
import com.devsenior.campusflow.cursos.model.Curso;
import com.devsenior.campusflow.cursos.repository.CursoRepository;
import com.devsenior.campusflow.usuarios.model.RolUsuario;
import com.devsenior.campusflow.usuarios.model.Usuario;
import com.devsenior.campusflow.usuarios.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CursoService {

    private final CursoRepository cursoRepository;
    private final UsuarioRepository usuarioRepository;

    public CursoService(CursoRepository cursoRepository, UsuarioRepository usuarioRepository) {
        this.cursoRepository = cursoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public CursoResponse crear(CrearCursoRequest request) {
        Usuario instructor = usuarioRepository.findById(request.getInstructorId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No existe un usuario con id " + request.getInstructorId()));
        if (instructor.getRol() != RolUsuario.INSTRUCTOR
                && instructor.getRol() != RolUsuario.ADMINISTRADOR) {
            throw new IllegalArgumentException("El usuario seleccionado no puede ser instructor");
        }

        Curso curso = new Curso();
        curso.setNombre(request.getNombre());
        curso.setInstructor(instructor);

        Curso guardado = cursoRepository.save(curso);
        return CursoMapper.toResponse(guardado);
    }

    public List<CursoResponse> listarCursos() {
        return cursoRepository.findAll()
                .stream()
                .map(CursoMapper::toResponse)
                .collect(Collectors.toList());
    }

    public CursoResponse inscribirEstudiante(Long cursoId, Long estudianteId) {
        Curso curso = cursoRepository.findById(cursoId)
                .orElseThrow(() -> new ResourceNotFoundException("No existe un curso con id " + cursoId));

        Usuario estudiante = usuarioRepository.findById(estudianteId)
                .orElseThrow(() -> new ResourceNotFoundException("No existe un usuario con id " + estudianteId));
        if (estudiante.getRol() != RolUsuario.ESTUDIANTE) {
            throw new IllegalArgumentException("El usuario seleccionado no es un estudiante");
        }

        if (!curso.getEstudiantes().contains(estudiante)) {
            curso.getEstudiantes().add(estudiante);
        }
        Curso actualizado = cursoRepository.save(curso);
        return CursoMapper.toResponse(actualizado);
    }
}