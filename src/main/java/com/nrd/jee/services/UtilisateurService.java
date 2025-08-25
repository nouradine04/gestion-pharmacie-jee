package com.nrd.jee.services;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import com.nrd.jee.entities.Utilisateur;
import com.nrd.jee.utils.JpaUtil;
import org.mindrot.jbcrypt.BCrypt;

import java.util.List;

@Transactional
public class UtilisateurService {
    @PersistenceContext
    private EntityManager em;

    public void save(Utilisateur utilisateur) {
        // Enregistrement via JPA
        EntityManager em = JpaUtil.getEntityManager();
        em.getTransaction().begin();
        em.persist(utilisateur);
        em.getTransaction().commit();
        em.close();
    }

    public Utilisateur findById(Long id) {
        if (em == null) em = JpaUtil.getEntityManager();
        return em.find(Utilisateur.class, id);
    }

    public List<Utilisateur> findAll() {
        if (em == null) em = JpaUtil.getEntityManager();
        return em.createQuery("SELECT u FROM Utilisateur u", Utilisateur.class).getResultList();
    }

    public void update(Utilisateur utilisateur) {
        if (em == null) em = JpaUtil.getEntityManager();
        em.getTransaction().begin();
        em.merge(utilisateur);
        em.getTransaction().commit();
    }

    public void delete(Long id) {
        if (em == null) em = JpaUtil.getEntityManager();
        Utilisateur u = findById(id);
        if (u != null) {
            em.getTransaction().begin();
            em.remove(u);
            em.getTransaction().commit();
        }
    }

    public Utilisateur findByUsername(String username) {
        EntityManager em = JpaUtil.getEntityManager(); // <-- important
        List<Utilisateur> list = em.createQuery("SELECT u FROM Utilisateur u WHERE u.username = :username", Utilisateur.class)
                .setParameter("username", username)
                .getResultList();
        em.close(); // ferme ici aussi
        return list.isEmpty() ? null : list.get(0);
    }

}
