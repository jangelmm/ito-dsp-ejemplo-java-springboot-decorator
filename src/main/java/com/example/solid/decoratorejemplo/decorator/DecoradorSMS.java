package com.example.solid.decoratorejemplo.decorator;

import com.example.solid.decoratorejemplo.component.Notificador;

public class DecoradorSMS extends NotificadorDecorador {
    public DecoradorSMS(Notificador notificador) {
        super(notificador);
    }

    @Override
    public String enviar(String mensaje) {
        String resultadoBase = super.enviar(mensaje);
        // Añade la funcionalidad SMS
        return resultadoBase + "\n + Enviando también por SMS: '" + mensaje + "'";
    }
}