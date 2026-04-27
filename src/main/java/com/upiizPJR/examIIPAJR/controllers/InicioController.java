package com.upiizPJR.examIIPAJR.controllers;

import com.upiizPJR.examIIPAJR.entities.Usuario;
import com.upiizPJR.examIIPAJR.entities.Venta;
import com.upiizPJR.examIIPAJR.repositories.ProductoRepository;
import com.upiizPJR.examIIPAJR.repositories.UsuarioRepository;
import com.upiizPJR.examIIPAJR.repositories.VentaRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class InicioController {

    //  repositorios para hacer consultas directas y rápidas wazaaaa
    @Autowired private UsuarioRepository usuarioRepository;
    @Autowired private ProductoRepository productoRepository;
    @Autowired private VentaRepository ventaRepository;

    @GetMapping("/inicio")
    public String mostrarInicio(HttpSession session, Model model) {
        Usuario usuario = (Usuario) session.getAttribute("usuario");
        if (usuario == null) return "redirect:/auth/login";
        model.addAttribute("nombreUsuario", usuario.getNombre());

        // OBTENER ESTADISTICAS PARA LOS 4 CUADROS
        long totalOrdenes = ventaRepository.count();
        long totalProductos = productoRepository.count();
        long totalUsuarios = usuarioRepository.count();

        Double ingresosTotales = ventaRepository.sumarTotalVentas();
        if (ingresosTotales == null) ingresosTotales = 0.0; // sin errores si no hay ventas

        model.addAttribute("totalOrdenes", totalOrdenes);
        model.addAttribute("totalProductos", totalProductos);
        model.addAttribute("totalUsuarios", totalUsuarios);
        model.addAttribute("ingresosTotales", ingresosTotales);

        // PREPARAR DATOS PARA EL GRAPH
        List<Venta> todasLasVentas = ventaRepository.findAll();
        double[] ventasPorMes = new double[12]; // supuestamene esto es para tener un espacio para cada mes (Ene=0, Dic=11)

        for (Venta v : todasLasVentas) {
            int mes = v.getFecha().getMonthValue() - 1;
            ventasPorMes[mes] += v.getTotal();
        }

        model.addAttribute("ventasPorMes", ventasPorMes);

        List<Usuario> listaUsuarios = usuarioRepository.findAll();
        model.addAttribute("usuarios", listaUsuarios);

        return "inicio";
    }
}