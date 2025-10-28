package com.example.solid.decoratorejemplo.concrete;

import com.example.solid.decoratorejemplo.component.Notificador;
import org.springframework.stereotype.Component;

@Component("emailNotifier") // Bean base
public class NotificadorEmail implements Notificador {
    @Override
    public String enviar(String mensaje) {
        return "Enviando por Email: '" + mensaje + "'";
    }
}
