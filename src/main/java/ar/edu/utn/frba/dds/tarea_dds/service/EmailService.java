package ar.edu.utn.frba.dds.tarea_dds.service;

import ar.edu.utn.frba.dds.tarea_dds.domain.Alerta;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmailService {

    private final JavaMailSender emailSender;

    @Value("${spring.mail.username}")
    private String senderEmail;

    public EmailService(JavaMailSender emailSender) {
        this.emailSender = emailSender;
    }

    public void sendAlertEmail(Alerta alerta) {
        List<String> destinatarios = List.of(
                "admin@clima.com",
                "emergencias@clima.com",
                "meteorologia@clima.com"
        );

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(senderEmail);
        message.setTo(destinatarios.toArray(new String[0]));
        message.setSubject("¡ALERTA CLIMÁTICA! - Condiciones Peligrosas Detectadas");
        message.setText("Se ha detectado una alerta climática.\n\n" +
                "Detalle completo del clima:\n" +
                "Fecha y Hora: " + alerta.getFecha() + "\n" +
                "Temperatura: " + alerta.getTemperatura() + "°C\n" +
                "Humedad: " + alerta.getHumedad() + "%\n" +
                "Mensaje: " + alerta.getMensaje() + "\n\n" +
                "Por favor, tome las precauciones necesarias.");

        try {
            emailSender.send(message);
            System.out.println("Correo de alerta enviado exitosamente a: " + String.join(", ", destinatarios));
        } catch (Exception e) {
            System.err.println("Error enviando el correo de alerta: " + e.getMessage());
        }
    }
}
