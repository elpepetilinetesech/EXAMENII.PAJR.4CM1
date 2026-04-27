package com.upiizPJR.examIIPAJR.services;

import com.upiizPJR.examIIPAJR.entities.Usuario;
import com.upiizPJR.examIIPAJR.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // confirmar el Login
    public boolean autenticar(String boleta, String password) {
        Usuario usuario = usuarioRepository.findByBoleta(boleta);
        return usuario != null && usuario.getPassword().equals(password);
    }

    public void registrarUsuario(Usuario usuario) {
        usuarioRepository.save(usuario);
    }

    public Usuario obtenerPorBoleta(String boleta) {
        return usuarioRepository.findByBoleta(boleta);
    }
}