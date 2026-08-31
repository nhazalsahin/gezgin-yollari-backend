package com.gezginyollari.backend.service;

import com.gezginyollari.backend.model.Tur;
import com.gezginyollari.backend.repository.TurRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TurService {
    private final TurRepository turRepository;
    public TurService(TurRepository turRepository){
        this.turRepository = turRepository;
    }

    public List<Tur> tumTurlariGetir() {
        return turRepository.findAll();
    }

    public Tur turEkle(Tur tur){
        return turRepository.save(tur);
        //Tur nesnesinin id'si yoksa yeni kayıt ekler, 
        // id'si varsa mevcut kaydı günceller
    }

    public Tur idIleTurGetir(Long id) {
        return turRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Tur bulunamadı, id: " + id));
    }
    
    public void turSil(Long id) {
        turRepository.deleteById(id);
    }

    public Tur turGuncelle(Long id, Tur yeniTur) {
        Tur mevcutTur = turRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tur bulunamadı, id: " + id));

        mevcutTur.setBaslik(yeniTur.getBaslik());
        mevcutTur.setSure(yeniTur.getSure());
        mevcutTur.setAciklama(yeniTur.getAciklama());
        mevcutTur.setFiyat(yeniTur.getFiyat());
        mevcutTur.setResimYolu(yeniTur.getResimYolu());
        mevcutTur.setKonum(yeniTur.getKonum());

        return turRepository.save(mevcutTur);
    }

    public List konumaGoreFiltrele(String konum){
        if(konum == null || konum.trim().isEmpty()){
            return turRepository.findAll();
        } else {
            return turRepository.findByKonumContainingIgnoreCase(konum);    
        }
    }
    
        
}
