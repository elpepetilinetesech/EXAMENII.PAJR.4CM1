package com.upiizPJR.examIIPAJR.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void enviarCorreoRecuperacion(String destino, String passwordRecuperada) {
        SimpleMailMessage mensaje = new SimpleMailMessage();
        mensaje.setFrom("examenii.pajr.4cm1@gmail.com");
        mensaje.setTo(destino);
        mensaje.setSubject("Recuperación de Contraseña - Food Truck PJR");
        mensaje.setText("Hola,\n\nHas solicitado recuperar tu contraseña del sistema Food Truck PJR.\n\n"
                + "Tu contraseña actual es: " + passwordRecuperada + "\n\n"
                + "Te recomendamos iniciar sesión y guardarla en un lugar seguro.\n\n"
                + "Saludos del equipo de administración.");

        mailSender.send(mensaje);
    }
}