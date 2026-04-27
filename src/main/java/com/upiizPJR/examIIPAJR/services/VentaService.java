package com.upiizPJR.examIIPAJR.services;

import com.upiizPJR.examIIPAJR.entities.DetalleVenta;
import com.upiizPJR.examIIPAJR.entities.Producto;
import com.upiizPJR.examIIPAJR.entities.Venta;
import com.upiizPJR.examIIPAJR.repositories.DetalleVentaRepository;
import com.upiizPJR.examIIPAJR.repositories.ProductoRepository;
import com.upiizPJR.examIIPAJR.repositories.VentaRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class VentaService {

    @Autowired private VentaRepository ventaRepository;
    @Autowired private DetalleVentaRepository detalleVentaRepository;
    @Autowired private ProductoRepository productoRepository;

    public List<Venta> obtenerTodasLasVentas() {
        return ventaRepository.findAll();
    }

    @Transactional
    public void registrarVentaMultiple(List<Long> productoIds, List<Integer> cantidades, String cliente) {
        Double totalVenta = 0.0;

        // venta vacía primero para obtener su ID
        Venta venta = new Venta();
        venta.setFecha(LocalDateTime.now());
        venta.setCliente(cliente);
        venta.setTotal(0.0); // Lo actualizaremos al final
        venta = ventaRepository.save(venta);

        // recorrer las listas que llegaron del formulario
        for (int i = 0; i < productoIds.size(); i++) {
            Long pId = productoIds.get(i);
            Integer cant = cantidades.get(i);
            Producto p = productoRepository.findById(pId).orElseThrow();

            // validar stock
            if (p.getStock() < cant) {
                throw new RuntimeException("No hay suficiente stock de: " + p.getNombre());
            }

            // subtotal
            double subtotal = p.getPrecio() * cant;
            totalVenta += subtotal;

            // detalle
            DetalleVenta dv = new DetalleVenta();
            dv.setVenta(venta);
            dv.setProducto(p);
            dv.setCantidad(cant);
            dv.setSubtotal(subtotal);
            detalleVentaRepository.save(dv);

            // restar el stock
            p.setStock(p.getStock() - cant);
            productoRepository.save(p);
        }

        // total final del ticket
        venta.setTotal(totalVenta);
        ventaRepository.save(venta);
    }

    // venta por su ID
    public Venta obtenerVentaPorId(Long id) {
        return ventaRepository.findById(id).orElse(null);
    }

    // lista de platillos de esa venta
    public List<DetalleVenta> obtenerDetallesDeVenta(Long ventaId) {
        return detalleVentaRepository.findByVentaId(ventaId);
    }
}