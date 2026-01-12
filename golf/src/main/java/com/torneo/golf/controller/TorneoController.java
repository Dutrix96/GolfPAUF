package com.torneo.golf.controller;

import com.torneo.golf.service.TorneoService;
import com.torneo.golf.view.GanadorView;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TorneoController {

    private final TorneoService torneoService;

    public TorneoController(TorneoService torneoService) {
        this.torneoService = torneoService;
    }

    @GetMapping("/api/ganadores/{idTorneo}")
    public List<GanadorView> ganadores(@PathVariable("idTorneo") Long idTorneo) {
        return torneoService.ganadores(idTorneo);
    }

    @PostMapping("/api/repartoDinero")
    public void repartoDinero(@RequestParam Long idTorneo) {
        torneoService.repartoDinero(idTorneo);
    }


}
