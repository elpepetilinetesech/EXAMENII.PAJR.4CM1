package com.upiizPJR.examIIPAJR.controllers;

import com.upiizPJR.examIIPAJR.entities.Usuario;
import com.upiizPJR.examIIPAJR.entities.Venta;
import com.upiizPJR.examIIPAJR.entities.DetalleVenta;
import com.upiizPJR.examIIPAJR.services.VentaService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/facturacion")
public class FacturacionController {

    @Autowired
    private VentaService ventaService;

    @GetMapping
    public String listarParaFacturar(HttpSession session, Model model) {
        Usuario usuario = (Usuario) session.getAttribute("usuario");
        if (usuario == null) return "redirect:/auth/login";

        model.addAttribute("nombreUsuario", usuario.getNombre());
        model.addAttribute("ventas", ventaService.obtenerTodasLasVentas());

        return "facturacion";
    }

    @GetMapping("/generar/{id}")
    public String generarFactura(@PathVariable("id") Long id, HttpSession session, Model model) {
        Usuario usuario = (Usuario) session.getAttribute("usuario");
        if (usuario == null) return "redirect:/auth/login";

        model.addAttribute("nombreUsuario", usuario.getNombre());

        Venta venta = ventaService.obtenerVentaPorId(id);
        List<DetalleVenta> detalles = ventaService.obtenerDetallesDeVenta(id);

        model.addAttribute("venta", venta);
        model.addAttribute("detalles", detalles);

        return "factura_detalle";
    }
}