package com.station.repository;

import com.station.entity.Carburant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarburantRepository extends JpaRepository<Carburant, Integer> {
    Carburant findByNom(String nom);
}
