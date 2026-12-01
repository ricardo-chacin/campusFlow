package com.devsenior.campusflow.usuarios.repository;

import com.devsenior.campusflow.usuarios.model.Usuario;
import org.springframework.data.repository.CrudRepository;

public interface UsuarioRepository extends CrudRepository<Usuario, Long> {
}
