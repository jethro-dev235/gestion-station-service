package com.station.repository;

import com.station.entity.Citerne;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CiterneRepository extends JpaRepository<Citerne, Integer> {
    Citerne findByCode(String code);
}
