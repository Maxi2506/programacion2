package com.usuarios.controllers;

import com.usuarios.dao.UsuarioDao;
import com.usuarios.models.Usuario;
import de.mkammerer.argon2.Argon2;
import de.mkammerer.argon2.Argon2Factory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class UsuarioController {

    @Autowired
    private UsuarioDao usuarioDao;

    @RequestMapping(value="usuarios")
    public List<Usuario> getUsuarios(){
        List <Usuario> user=usuarioDao.getUsuarios();
        return user;
    }

    @RequestMapping(value="/usuarios/{id}",method= RequestMethod.DELETE)
    public void eliminar (@PathVariable Long id) {
        usuarioDao.eliminar(id);
    }

    @RequestMapping(value="/usuarios", method=RequestMethod.POST)
    public void registrarUsuario(@RequestBody Usuario usuario){
        Argon2 argon2 = Argon2Factory.create(Argon2Factory.Argon2Types.ARGON2id);
        String hash = argon2.hash(1, 1024, 1, usuario.getPassword());
        usuario.setPassword(hash);
        usuarioDao.registrar(usuario);
    }

}
