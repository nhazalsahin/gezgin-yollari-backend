package com.gezginyollari.backend.repository;

import com.gezginyollari.backend.model.Mesaj;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MesajRepository extends JpaRepository<Mesaj, Long> {

}