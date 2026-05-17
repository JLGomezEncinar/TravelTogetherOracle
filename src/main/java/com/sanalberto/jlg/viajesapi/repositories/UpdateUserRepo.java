package com.sanalberto.jlg.viajesapi.repositories;

import com.sanalberto.jlg.viajesapi.Entities.Usuario;
import com.sanalberto.jlg.viajesapi.database.EmfSingleton;

import com.sanalberto.jlg.viajesapi.dtos.UpdateUserDTO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;


public class UpdateUserRepo {
    EntityManagerFactory emf = EmfSingleton.getInstance().getEmf();
    public String update(UpdateUserDTO updateUserDTO, String alias) {
        String respuesta = "";
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try{
           tx.begin();
            Usuario usuario = em.find(Usuario.class, alias);
            usuario.setCorreo(updateUserDTO.getCorreo());
            usuario.setPass(updateUserDTO.getPass());
            usuario.setTabaco(updateUserDTO.getTabaco());
            usuario.setMascota(updateUserDTO.getMascota());
            tx.commit();

            respuesta = "Usuario modificado exitosamente";
        } catch(Exception e){
            tx.rollback();
            respuesta = "Error al modificar usuario";
        }
        return respuesta;
    }
}
