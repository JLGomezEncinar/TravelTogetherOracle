package com.sanalberto.jlg.viajesapi.services;

import com.sanalberto.jlg.viajesapi.Entities.Usuario;
import com.sanalberto.jlg.viajesapi.dtos.RegisterDTO;
import com.sanalberto.jlg.viajesapi.dtos.UpdateUserDTO;
import com.sanalberto.jlg.viajesapi.repositories.UpdateUserRepo;

public class UpdateUserServices {
    private UpdateUserRepo updateUserRepo = new UpdateUserRepo();

    public String update(UpdateUserDTO updateUserDTO, String alias) {

        String respuesta = "";
        respuesta = updateUserRepo.update(updateUserDTO, alias);
        return respuesta;
    }
}
