package com.upiizPJR.examIIPAJR.repositories;

import com.upiizPJR.examIIPAJR.entities.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Long> {

    // sumar todos los totales de las ventas pro
    @Query("SELECT SUM(v.total) FROM Venta v")
    Double sumarTotalVentas();
}