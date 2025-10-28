package com.example.solid.decoratorejemplo.controller;

import com.example.solid.decoratorejemplo.component.Notificador;
import com.example.solid.decoratorejemplo.decorator.DecoradorSMS;
import com.example.solid.decoratorejemplo.decorator.DecoradorSlack;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notificar")
public class NotificacionController {

    private final Notificador notificadorBase;

    // Inyectamos el notificador base (Email)
    public NotificacionController(@Qualifier("emailNotifier") Notificador notificadorBase) {
        this.notificadorBase = notificadorBase;
    }

    @GetMapping
    public ResponseEntity<String> enviarNotificacion(
            @RequestParam String mensaje,
            @RequestParam(required = false) boolean conSms,
            @RequestParam(required = false) boolean conSlack) {

        // Empezamos con el notificador base
        Notificador notificadorActual = notificadorBase;

        // Aplicamos decoradores dinámicamente según los parámetros
        if (conSms) {
            notificadorActual = new DecoradorSMS(notificadorActual);
        }
        if (conSlack) {
            notificadorActual = new DecoradorSlack(notificadorActual);
        }

        // Llamamos al método en el objeto final (posiblemente decorado)
        String resultado = notificadorActual.enviar(mensaje);

        return ResponseEntity.ok(resultado);
    }
}