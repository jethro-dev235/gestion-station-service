package com.station.dao;

import com.station.entity.Pompe;
import com.station.util.EntityManagerUtil;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

public class PompeDAO {
    
    public void save(Pompe pompe) {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(pompe);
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
    
    public void update(Pompe pompe) {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(pompe);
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
            Pompe pompe = em.find(Pompe.class, id);
            if (pompe != null) {
                em.remove(pompe);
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
    
    public Pompe findById(Integer id) {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            return em.find(Pompe.class, id);
        } finally {
            em.close();
        }
    }
    
    public List<Pompe> findAll() {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            TypedQuery<Pompe> query = em.createQuery("SELECT p FROM Pompe p", Pompe.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    public Pompe findByNumero(String numero) {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            TypedQuery<Pompe> query = em.createQuery(
                "SELECT p FROM Pompe p WHERE p.numero = :numero", Pompe.class);
            query.setParameter("numero", numero);
            return query.getResultStream().findFirst().orElse(null);
        } finally {
            em.close();
        }
    }
    
    public List<Pompe> findByCarburant(Integer carburantId) {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            TypedQuery<Pompe> query = em.createQuery(
                "SELECT p FROM Pompe p WHERE p.carburant.id = :carburantId", Pompe.class);
            query.setParameter("carburantId", carburantId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    public List<Pompe> findActivePompe() {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            TypedQuery<Pompe> query = em.createQuery(
                "SELECT p FROM Pompe p WHERE p.active = true", Pompe.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}
