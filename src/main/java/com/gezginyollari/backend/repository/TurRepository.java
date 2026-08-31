package com.gezginyollari.backend.repository;

import com.gezginyollari.backend.model.Tur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TurRepository extends JpaRepository<Tur, Long> {
    //Tur → bu repository'nin hangi Entity ile çalışacağı
    //Long → o Entity'nin @Id alanının veri tipi 
    //(Tur.java'da id alanını Long yapmıştık)

    List <Tur> findByKonumContainingIgnoreCase(String konum);
    
}