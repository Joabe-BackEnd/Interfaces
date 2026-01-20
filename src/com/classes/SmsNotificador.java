package com.classes;

import com.interfaces.Notificador;

public class SmsNotificador implements Notificador {
    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("Mensagem nova! "+mensagem);
    }
}
