package com.upiizPJR.examIIPAJR.controllers;
import java.util.List;


import com.upiizPJR.examIIPAJR.entities.Usuario;
import com.upiizPJR.examIIPAJR.services.ProductoService;
import com.upiizPJR.examIIPAJR.services.VentaService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/ventas")
public class VentaController {

    @Autowired private VentaService ventaService;
    @Autowired private ProductoService productoService;

    @GetMapping
    public String listarVentas(HttpSession session, Model model) {
        Usuario usuario = (Usuario) session.getAttribute("usuario");
        if (usuario == null) return "redirect:/auth/login";
        model.addAttribute("nombreUsuario", usuario.getNombre());

        model.addAttribute("ventas", ventaService.obtenerTodasLasVentas());
        return "ventas";
    }


    @GetMapping("/nueva")
    public String nuevaVenta(HttpSession session, Model model) {
        Usuario usuario = (Usuario) session.getAttribute("usuario");
        if (usuario == null) return "redirect:/auth/login";
        model.addAttribute("nombreUsuario", usuario.getNombre());

        // mandamos el menú
        model.addAttribute("productos", productoService.obtenerTodos());
        return "venta_form";
    }



    @PostMapping("/guardar")
    public String procesarVentaMultiple(@RequestParam("productoId") List<Long> productoIds,
                                        @RequestParam("cantidad") List<Integer> cantidades,
                                        @RequestParam("cliente") String cliente) {

        ventaService.registrarVentaMultiple(productoIds, cantidades, cliente);

        return "redirect:/ventas";
    }
}