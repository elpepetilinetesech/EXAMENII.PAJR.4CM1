package com.upiizPJR.examIIPAJR.repositories;

import com.upiizPJR.examIIPAJR.entities.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
}