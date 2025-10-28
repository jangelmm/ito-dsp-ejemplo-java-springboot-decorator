package com.example.solid.decoratorejemplo.decorator;

import com.example.solid.decoratorejemplo.component.Notificador;

public class DecoradorSlack extends NotificadorDecorador {
    public DecoradorSlack(Notificador notificador) {
        super(notificador);
    }

    @Override
    public String enviar(String mensaje) {
        String resultadoBase = super.enviar(mensaje);
        // Añade la funcionalidad Slack
        return resultadoBase + "\n + Enviando también por Slack: '" + mensaje + "'";
    }
}