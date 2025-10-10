package com.usuarios.dao;

import com.usuarios.models.Usuario;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface UsuarioDao {

    List<Usuario> getUsuarios();

    void eliminar(Long id);

    void registrar(Usuario usuario);

    boolean verificarCredenciales(Usuario usuario);
}
