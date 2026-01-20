package com.classes;

import com.interfaces.Notificador;
import com.servicos.UsuarioService;

public class WhatsappNotificador implements Notificador {

    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("Notificação: " + mensagem);
    }
}
