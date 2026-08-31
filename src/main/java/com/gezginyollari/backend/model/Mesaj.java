package com.gezginyollari.backend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "mesajlar")
public class Mesaj {

    @Id
   @SequenceGenerator(name = "mesaj_seq", sequenceName = "mesaj_sequence", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "mesaj_seq")
    private Long id;

    @Column(nullable = false)
    private String ad;

    @Column(nullable = false)
    private String soyad;

    @Column(nullable = false)
    private String eposta;

    private String telefon;

    private String turTercihi;

    @Column(length = 2000)
    private String mesaj;

    @Column(columnDefinition = "TIMESTAMP")
    private LocalDateTime gonderilmeTarihi;

    public Mesaj() {
        this.gonderilmeTarihi = LocalDateTime.now();
    }

    // Getter ve Setter'lar
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAd() { return ad; }
    public void setAd(String ad) { this.ad = ad; }

    public String getSoyad() { return soyad; }
    public void setSoyad(String soyad) { this.soyad = soyad; }

    public String getEposta() { return eposta; }
    public void setEposta(String eposta) { this.eposta = eposta; }

    public String getTelefon() { return telefon; }
    public void setTelefon(String telefon) { this.telefon = telefon; }

    public String getTurTercihi() { return turTercihi; }
    public void setTurTercihi(String turTercihi) { this.turTercihi = turTercihi; }

    public String getMesaj() { return mesaj; }
    public void setMesaj(String mesaj) { this.mesaj = mesaj; }

    public LocalDateTime getGonderilmeTarihi() { return gonderilmeTarihi; }
    public void setGonderilmeTarihi(LocalDateTime gonderilmeTarihi) { this.gonderilmeTarihi = gonderilmeTarihi; }
}