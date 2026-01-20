package com.main;

import com.classes.EmailNotificador;
import com.classes.SmsNotificador;
import com.classes.WhatsappNotificador;
import com.interfaces.Notificador;
import com.servicos.UsuarioService;

public class Main {
    static void main(String[] args) {

        Notificador n1 = new WhatsappNotificador();
        Notificador n2 = new EmailNotificador();
        Notificador n3 = new SmsNotificador();

        UsuarioService userWhatsApp = new UsuarioService(n1);
        UsuarioService userEmail = new UsuarioService(n2);
        UsuarioService userSMS = new UsuarioService(n3);

        userWhatsApp.registrar("Joabe");
        System.out.println("\n");
        userEmail.registrar("Alan");
        System.out.println("\n");
        userSMS.registrar("Aurea");





    }
}
