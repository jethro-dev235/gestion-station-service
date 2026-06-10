package com.station.dao;

import com.station.entity.Vente;
import com.station.util.EntityManagerUtil;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import java.time.LocalDateTime;
import java.util.List;

public class VenteDAO {
    
    public void save(Vente vente) {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(vente);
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
    
    public void update(Vente vente) {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(vente);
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
            Vente vente = em.find(Vente.class, id);
            if (vente != null) {
                em.remove(vente);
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
    
    public Vente findById(Integer id) {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            return em.find(Vente.class, id);
        } finally {
            em.close();
        }
    }
    
    public List<Vente> findAll() {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            TypedQuery<Vente> query = em.createQuery("SELECT v FROM Vente v", Vente.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    public List<Vente> findByDate(LocalDateTime dateDebut, LocalDateTime dateFin) {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            TypedQuery<Vente> query = em.createQuery(
                "SELECT v FROM Vente v WHERE v.dateVente BETWEEN :dateDebut AND :dateFin", Vente.class);
            query.setParameter("dateDebut", dateDebut);
            query.setParameter("dateFin", dateFin);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    public List<Vente> findByCarburant(Integer carburantId) {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            TypedQuery<Vente> query = em.createQuery(
                "SELECT v FROM Vente v WHERE v.carburant.id = :carburantId", Vente.class);
            query.setParameter("carburantId", carburantId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    public List<Vente> findByEmploye(Integer employeId) {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            TypedQuery<Vente> query = em.createQuery(
                "SELECT v FROM Vente v WHERE v.employe.id = :employeId", Vente.class);
            query.setParameter("employeId", employeId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    public List<Vente> findByPompe(Integer pompeId) {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            TypedQuery<Vente> query = em.createQuery(
                "SELECT v FROM Vente v WHERE v.pompe.id = :pompeId", Vente.class);
            query.setParameter("pompeId", pompeId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}
