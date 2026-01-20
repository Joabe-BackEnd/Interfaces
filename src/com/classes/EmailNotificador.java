package com.classes;

import com.interfaces.Notificador;

public class EmailNotificador implements Notificador {
    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("Novo email recebido: "+ mensagem);
    }
}
