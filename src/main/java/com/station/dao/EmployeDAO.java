package com.station.dao;

import com.station.entity.Employe;
import com.station.util.EntityManagerUtil;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

public class EmployeDAO {
    
    public void save(Employe employe) {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(employe);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }
    
    public void update(Employe employe) {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(employe);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }
    
    public void delete(Integer id) {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Employe employe = em.find(Employe.class, id);
            if (employe != null) {
                em.remove(employe);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }
    
    public Employe findById(Integer id) {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            return em.find(Employe.class, id);
        } finally {
            em.close();
        }
    }
    
    public List<Employe> findAll() {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            TypedQuery<Employe> query = em.createQuery("SELECT e FROM Employe e", Employe.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    public Employe findByMatricule(String matricule) {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            TypedQuery<Employe> query = em.createQuery(
                "SELECT e FROM Employe e WHERE e.matricule = :matricule", Employe.class);
            query.setParameter("matricule", matricule);
            return query.getResultStream().findFirst().orElse(null);
        } finally {
            em.close();
        }
    }
    
    public List<Employe> findByPoste(String poste) {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            TypedQuery<Employe> query = em.createQuery(
                "SELECT e FROM Employe e WHERE e.poste = :poste", Employe.class);
            query.setParameter("poste", poste);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}
