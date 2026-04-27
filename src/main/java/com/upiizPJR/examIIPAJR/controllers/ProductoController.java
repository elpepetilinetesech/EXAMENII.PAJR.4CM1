package com.upiizPJR.examIIPAJR.controllers;

import com.upiizPJR.examIIPAJR.entities.Usuario;
import com.upiizPJR.examIIPAJR.services.ProductoService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.upiizPJR.examIIPAJR.entities.Producto;

@Controller
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @GetMapping
    public String listarProductos(HttpSession session, Model model) {
        Usuario usuario = (Usuario) session.getAttribute("usuario");
        if (usuario == null) {
            return "redirect:/auth/login";
        }

        model.addAttribute("nombreUsuario", usuario.getNombre());
        // lista de productos a la vista
        model.addAttribute("productos", productoService.obtenerTodos());

        return "productos";
    }

    // página con el formulario
    @GetMapping("/nuevo")
    public String mostrarFormularioDeNuevoProducto(HttpSession session, Model model) {
        Usuario usuario = (Usuario) session.getAttribute("usuario");
        if (usuario == null) {
            return "redirect:/auth/login";
        }
        model.addAttribute("nombreUsuario", usuario.getNombre());
        model.addAttribute("producto", new Producto());

        return "producto_form";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioDeEditar(@PathVariable("id") Long id, HttpSession session, Model model) {
        Usuario usuario = (Usuario) session.getAttribute("usuario");
        if (usuario == null) return "redirect:/auth/login";
        model.addAttribute("nombreUsuario", usuario.getNombre());

        Producto producto = productoService.obtenerPorId(id);
        model.addAttribute("producto", producto);

        return "producto_form"; // reutilizar la plantilla jejej
    }

    @GetMapping("/confirmar-eliminar/{id}")
    public String confirmarEliminar(@PathVariable("id") Long id, HttpSession session, Model model) {
        Usuario usuario = (Usuario) session.getAttribute("usuario");
        if (usuario == null) return "redirect:/auth/login";
        model.addAttribute("nombreUsuario", usuario.getNombre());

        // buscar el producto para mostrar sus datos en la pantalla de advertencia
        Producto producto = productoService.obtenerPorId(id);
        model.addAttribute("producto", producto);

        return "producto_eliminar";
    }


    @PostMapping("/eliminar/{id}")
    public String eliminarProducto(@PathVariable("id") Long id) {
        productoService.eliminar(id);
        return "redirect:/productos";
    }

    //  los datos del formulario y guardarlos en Aiven
    @PostMapping("/guardar")
    public String guardarProducto(@ModelAttribute("producto") Producto producto) {
        productoService.guardar(producto);
        return "redirect:/productos";
    }
}