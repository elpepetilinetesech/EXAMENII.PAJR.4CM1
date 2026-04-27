package com.upiizPJR.examIIPAJR.repositories;

import com.upiizPJR.examIIPAJR.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Usuario findByBoleta(String boleta);
}