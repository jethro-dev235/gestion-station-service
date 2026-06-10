package com.station.dao;

import com.station.entity.Citerne;
import com.station.util.EntityManagerUtil;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

public class CiterneDAO {
    
    public void save(Citerne citerne) {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(citerne);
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
    
    public void update(Citerne citerne) {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(citerne);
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
            Citerne citerne = em.find(Citerne.class, id);
            if (citerne != null) {
                em.remove(citerne);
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
    
    public Citerne findById(Integer id) {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            return em.find(Citerne.class, id);
        } finally {
            em.close();
        }
    }
    
    public List<Citerne> findAll() {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            TypedQuery<Citerne> query = em.createQuery("SELECT c FROM Citerne c", Citerne.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    public Citerne findByCode(String code) {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            TypedQuery<Citerne> query = em.createQuery(
                "SELECT c FROM Citerne c WHERE c.code = :code", Citerne.class);
            query.setParameter("code", code);
            return query.getResultStream().findFirst().orElse(null);
        } finally {
            em.close();
        }
    }
    
    public List<Citerne> findByCarburant(Integer carburantId) {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            TypedQuery<Citerne> query = em.createQuery(
                "SELECT c FROM Citerne c WHERE c.carburant.id = :carburantId", Citerne.class);
            query.setParameter("carburantId", carburantId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    public List<Citerne> findLowLevelCiternes() {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            TypedQuery<Citerne> query = em.createQuery(
                "SELECT c FROM Citerne c WHERE c.quantiteActuelle < (c.capaciteMax * 0.2)", Citerne.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}
