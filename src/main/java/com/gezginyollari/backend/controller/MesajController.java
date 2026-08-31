package com.gezginyollari.backend.controller;

import com.gezginyollari.backend.model.Mesaj;
import com.gezginyollari.backend.service.MesajService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/iletisim")
@CrossOrigin(origins = "*")
public class MesajController {

    private final MesajService mesajService;

    public MesajController(MesajService mesajService) {
        this.mesajService = mesajService;
    }

    @PostMapping
    public Mesaj mesajGonder(@RequestBody Mesaj mesaj) {
        return mesajService.mesajKaydet(mesaj);
    }

    @GetMapping
    public List<Mesaj> tumMesajlar() {
        return mesajService.tumMesajlariGetir();
    }
}