package com.example.solid.decoratorejemplo.decorator;

import com.example.solid.decoratorejemplo.component.Notificador;

// No necesita ser @Component, ya que lo instanciaremos manualmente al decorar
public abstract class NotificadorDecorador implements Notificador {
    protected Notificador notificadorEnvuelto;

    public NotificadorDecorador(Notificador notificador) {
        this.notificadorEnvuelto = notificador;
    }

    @Override
    public String enviar(String mensaje) {
        return notificadorEnvuelto.enviar(mensaje); // Delega por defecto
    }
}