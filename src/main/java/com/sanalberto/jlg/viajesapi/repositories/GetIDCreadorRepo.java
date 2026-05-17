package com.sanalberto.jlg.viajesapi.repositories;

import com.sanalberto.jlg.viajesapi.Entities.Usuario;
import com.sanalberto.jlg.viajesapi.database.EmfSingleton;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Query;

public class GetIDCreadorRepo {
    EntityManagerFactory emf = EmfSingleton.getInstance().getEmf();
    public Usuario findByAlias(String alias){
        Usuario usuario = null;
        try(EntityManager em = emf.createEntityManager()){
            Query consulta = em.createQuery("SELECT u FROM Usuario u WHERE u.alias = :alias").setParameter("alias", alias);
            usuario = (Usuario) consulta.getSingleResult();
        }
        return usuario;
    }

}
