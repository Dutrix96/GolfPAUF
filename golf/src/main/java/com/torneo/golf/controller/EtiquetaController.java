package com.torneo.golf.controller;

import com.torneo.golf.model.Etiqueta;
import com.torneo.golf.repository.EtiquetaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EtiquetaController {

    @Autowired
    private EtiquetaRepository etiquetaRepository;

    @PostMapping("/api/insertarEtiqueta")
    public Etiqueta insertar(@RequestBody Etiqueta etiqueta) {
        return etiquetaRepository.save(etiqueta);
    }
}
