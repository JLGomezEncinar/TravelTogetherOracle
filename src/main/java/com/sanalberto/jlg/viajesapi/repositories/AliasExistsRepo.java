package com.sanalberto.jlg.viajesapi.repositories;

import com.sanalberto.jlg.viajesapi.database.EmfSingleton;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

public class AliasExistsRepo {
    EntityManagerFactory emf = EmfSingleton.getInstance().getEmf();
    public boolean exists(String alias) {
        boolean exists = false;
        try (EntityManager em = emf.createEntityManager()) {
            Long ocurrencias = em.createQuery("select count(u) from Usuario u where u.alias = : alias", Long.class).setParameter("alias", alias).getSingleResult();
            if  (ocurrencias > 0) {
                exists = true;
            }
        }
       return exists;
    }
}
