package com.gezginyollari.backend.controller;

import com.gezginyollari.backend.model.Tur;
import com.gezginyollari.backend.service.TurService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/turlar")
@CrossOrigin(origins = "*")
//Frontend'in backend'e istek atması, tarayıcıların güvenlik 
// kuralı olan CORS engeline takılır — farklı "origin"lerin
//birbirine konuşması varsayılan olarak yasaktır
public class TurController {

    private final TurService turService;

    public TurController(TurService turService) {
        this.turService = turService;
    }

    @GetMapping
    public List<Tur> tumTurlar(@RequestParam(required = false) String konum) {
        return turService.konumaGoreFiltrele(konum);
    }

    @GetMapping("/{id}")
    public Tur turGetir(@PathVariable Long id) {
        return turService.idIleTurGetir(id);
    }

    @PostMapping //JSON'ı java nesnesine çevirir
    public Tur turEkle(@RequestBody Tur tur) {
        return turService.turEkle(tur);
    }

    @DeleteMapping("/{id}")
    public void turSil(@PathVariable Long id) {
        turService.turSil(id);
    }

    @PutMapping("/{id}")
    public Tur turGuncelle(@PathVariable Long id, @RequestBody Tur tur) {
        return turService.turGuncelle(id, tur);
    }

}