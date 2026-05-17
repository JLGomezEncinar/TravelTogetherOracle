package com.sanalberto.jlg.viajesapi.repositories;

import com.sanalberto.jlg.viajesapi.Entities.Usuario;
import com.sanalberto.jlg.viajesapi.database.EmfSingleton;
import com.sanalberto.jlg.viajesapi.dtos.RegisterDTO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

public class RegisterRepo {
    EntityManagerFactory emf = EmfSingleton.getInstance().getEmf();
    public String register(Usuario usuario) {
        String respuesta = "";
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            em.persist(usuario);
            em.getTransaction().commit();
            respuesta = "Usuario registrado";

        } catch (Exception e) {
            respuesta = "Error en el servidor";

        }
        return respuesta;
    }
}
