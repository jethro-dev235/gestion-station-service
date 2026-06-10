package com.station.dao;

import com.station.entity.Carburant;
import com.station.util.EntityManagerUtil;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.util.List;

public class CarburantDAO {
    
    public void save(Carburant carburant) {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(carburant);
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
    
    public void update(Carburant carburant) {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(carburant);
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
            Carburant carburant = em.find(Carburant.class, id);
            if (carburant != null) {
                em.remove(carburant);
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
    
    public Carburant findById(Integer id) {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            return em.find(Carburant.class, id);
        } finally {
            em.close();
        }
    }
    
    public List<Carburant> findAll() {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            TypedQuery<Carburant> query = em.createQuery("SELECT c FROM Carburant c", Carburant.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    public Carburant findByNom(String nom) {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            TypedQuery<Carburant> query = em.createQuery(
                "SELECT c FROM Carburant c WHERE c.nom = :nom", Carburant.class);
            query.setParameter("nom", nom);
            return query.getResultStream().findFirst().orElse(null);
        } finally {
            em.close();
        }
    }
}
