package com.station.repository;

import com.station.entity.Pompe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PompeRepository extends JpaRepository<Pompe, Integer> {
    Pompe findByNumero(String numero);
}
