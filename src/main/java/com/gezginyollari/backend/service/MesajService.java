package com.gezginyollari.backend.service;

import com.gezginyollari.backend.model.Mesaj;
import com.gezginyollari.backend.repository.MesajRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MesajService {

    private final MesajRepository mesajRepository;

    public MesajService(MesajRepository mesajRepository) {
        this.mesajRepository = mesajRepository;
    }

    public Mesaj mesajKaydet(Mesaj mesaj) {
        return mesajRepository.save(mesaj);
    }

    public List<Mesaj> tumMesajlariGetir() {
        return mesajRepository.findAll();
    }
}
