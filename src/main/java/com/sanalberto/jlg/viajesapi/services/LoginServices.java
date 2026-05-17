package com.sanalberto.jlg.viajesapi.services;

import com.sanalberto.jlg.viajesapi.Entities.Usuario;
import com.sanalberto.jlg.viajesapi.repositories.LoginRepo;

public class LoginServices {
    private LoginRepo loginRepo = new LoginRepo();

    public Usuario login(String correo, String password) {
        Usuario usuario = loginRepo.findAdmin(correo, password);
        // Si hay un usuario con los datos devolvemos una respuesta


        return usuario; // Fallo de autenticación
    }
}
