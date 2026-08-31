package com.gezginyollari.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "turlar")
public class Tur {

    @Id
@SequenceGenerator(name = "tur_seq", sequenceName = "tur_sequence", allocationSize = 1)
@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "tur_seq")
    //id değerini elle vermeyeceğim auto-increment demek
    private Long id;

    @Column(nullable = false)
    private String baslik;

    private String sure;

    @Column(length = 1000)
    private String aciklama;

    private Double fiyat;

    private String resimYolu;

    private String konum;

    // Constructor (boş) - JPA'nın gerektirdiği
    public Tur() {
    }

    // Getter ve Setter'lar
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBaslik() {
        return baslik;
    }

    public void setBaslik(String baslik) {
        this.baslik = baslik;
    }

    public String getSure() {
        return sure;
    }

    public void setSure(String sure) {
        this.sure = sure;
    }

    public String getAciklama() {
        return aciklama;
    }

    public void setAciklama(String aciklama) {
        this.aciklama = aciklama;
    }

    public Double getFiyat() {
        return fiyat;
    }

    public void setFiyat(Double fiyat) {
        this.fiyat = fiyat;
    }

    public String getResimYolu() {
        return resimYolu;
    }

    public void setResimYolu(String resimYolu) {
        this.resimYolu = resimYolu;
    }

    public String getKonum() {
        return konum;
    }

    public void setKonum(String konum) {
        this.konum = konum;
    }
}