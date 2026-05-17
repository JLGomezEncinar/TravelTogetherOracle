package com.sanalberto.jlg.viajesapi.services;

import com.sanalberto.jlg.viajesapi.Entities.Usuario;
import com.sanalberto.jlg.viajesapi.dtos.RegisterDTO;
import com.sanalberto.jlg.viajesapi.repositories.AliasExistsRepo;
import com.sanalberto.jlg.viajesapi.repositories.EmailExistsRepo;
import com.sanalberto.jlg.viajesapi.repositories.RegisterRepo;

public class RegisterServices {
    private RegisterRepo registerRepo = new RegisterRepo();
    private AliasExistsRepo aliasExistsRepo = new AliasExistsRepo();
    private EmailExistsRepo emailExistsRepo = new EmailExistsRepo();
    public String insert(RegisterDTO registerDTO) {
        String respuesta = "";
        Usuario usuario = new Usuario();
        if (!aliasExistsRepo.exists(registerDTO.getAlias())){
            if (!emailExistsRepo.exists(registerDTO.getCorreo())){
                usuario.setNombre(registerDTO.getNombre());
                usuario.setAlias(registerDTO.getAlias());
                usuario.setCorreo(registerDTO.getCorreo());
                usuario.setPass(registerDTO.getPassword());
                usuario.setTabaco(convertirTabaco(registerDTO.getTabaco()));
                usuario.setMascota(convertirMascota(registerDTO.getMascota()));
                respuesta = registerRepo.register(usuario);

            } else {
                respuesta = "Ya existe un usuario con ese correo";
            }
        } else {
            respuesta = "Ya existe un usuario con ese alias";
        }
        return respuesta;
    }
    public String convertirTabaco (int opcion) {
        String respuesta = "";
        switch (opcion) {
            case 1 ->
                respuesta = "FUMADOR";
            case 2 ->
                respuesta = "TOLERANTE";
            case 3 ->
                respuesta = "INTOLERANTE";
            default -> respuesta = null;

        }
        return respuesta;
    }
    public String convertirMascota (int opcion) {
        String respuesta = "";
        switch (opcion) {
            case 1 ->
                    respuesta = "ASISTENCIA";
            case 2 ->
                    respuesta = "COMPAÑÍA";
            case 3 ->
                    respuesta = "TOLERANTE";
            case 4 ->
                    respuesta = "INTOLERANTE";
            default -> respuesta = null;

        }
        return respuesta;
    }
}
