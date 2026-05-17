package com.sanalberto.jlg.viajesapi.repositories;

import com.sanalberto.jlg.viajesapi.database.EmfSingleton;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

public class EmailExistsRepo {
    EntityManagerFactory emf = EmfSingleton.getInstance().getEmf();
    public boolean exists(String correo) {

        boolean exists = false;
        try (EntityManager em = emf.createEntityManager()) {
            Long ocurrencias = em.createQuery("select count(u) from Usuario u where u.correo = : correo", Long.class).setParameter("correo", correo).getSingleResult();
            if  (ocurrencias > 0) {
                exists = true;
            }
        }
        return exists;
    }

}
