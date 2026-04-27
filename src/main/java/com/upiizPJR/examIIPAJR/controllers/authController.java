package com.upiizPJR.examIIPAJR.controllers;

import com.upiizPJR.examIIPAJR.entities.Usuario;
import com.upiizPJR.examIIPAJR.repositories.UsuarioRepository;
import com.upiizPJR.examIIPAJR.services.EmailService;
import com.upiizPJR.examIIPAJR.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/auth")
public class authController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private EmailService emailService;

    // Muestra la página de login
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // Procesa el formulario
    @PostMapping("/login")
    public String procesarLogin(@RequestParam("boleta") String boleta,
                                @RequestParam("password") String password,
                                HttpSession session,
                                Model model) {


        Usuario usuario = usuarioRepository.findByBoleta(boleta);

        if (usuario != null && usuario.getPassword().equals(password)) {
            session.setAttribute("usuario", usuario);
            return "redirect:/inicio";
        } else {
            model.addAttribute("error", "Boleta o contraseña incorrectos. Por favor, intenta de nuevo.");
            return "login"; // Regresamos la vista, NO un redirect
        }
    }


    // Mostrar la página de registro
    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @GetMapping("/forgot-password")
    public String mostrarOlvido() {
        return "forgot-password";
    }

    @PostMapping("/recuperar-password")
    public String procesarRecuperacion(@RequestParam("boleta") String boleta, Model model) {
        Usuario usuario = usuarioRepository.findByBoleta(boleta);

        if (usuario != null && usuario.getCorreo() != null) {
            try {
                emailService.enviarCorreoRecuperacion(usuario.getCorreo(), usuario.getPassword());
                model.addAttribute("mensajeExito", "¡Listo! Revisa tu bandeja de entrada (" + usuario.getCorreo() + ").");
            } catch (Exception e) {
                model.addAttribute("error", "Error técnico al enviar el correo. Revisa tu conexión.");
            }
        } else {
            model.addAttribute("error", "No encontramos ningún usuario con esa boleta o no tiene correo registrado.");
        }

        return "forgot-password";
    }

    // Procesar el registro
    @PostMapping("/register")
    public String procesarRegistro(@RequestParam("nombre") String nombre, @RequestParam("correo") String correo, @RequestParam("boleta") String boleta, @RequestParam("password") String password) {

        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setNombre(nombre);
        nuevoUsuario.setCorreo(correo);
        nuevoUsuario.setBoleta(boleta);
        nuevoUsuario.setPassword(password);
        nuevoUsuario.setRol("TRABAJADOR");

        usuarioService.registrarUsuario(nuevoUsuario);

        return "redirect:/auth/login";
    }
}