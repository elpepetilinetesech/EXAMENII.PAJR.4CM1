package com.upiizPJR.examIIPAJR.services;

import com.upiizPJR.examIIPAJR.entities.Producto;
import com.upiizPJR.examIIPAJR.repositories.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    public List<Producto> obtenerTodos() {
        return productoRepository.findAll();
    }

    public void guardar(Producto producto) {
        productoRepository.save(producto);
    }

    public void eliminar(Long id) {
        productoRepository.deleteById(id);
    }
    public Producto obtenerPorId(Long id) {

        return productoRepository.findById(id).orElse(null);
    }
}