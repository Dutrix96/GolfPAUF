package com.torneo.golf.service;

import com.torneo.golf.model.Etiqueta;
import com.torneo.golf.model.Jugador;
import com.torneo.golf.model.Torneo;
import com.torneo.golf.repository.ClasificacionRepository;
import com.torneo.golf.repository.EtiquetaRepository;
import com.torneo.golf.repository.JugadorRepository;
import com.torneo.golf.repository.TorneoRepository;
import com.torneo.golf.view.GanadorView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TorneoService {

    @Autowired private ClasificacionRepository clasificacionRepository;
    @Autowired private JugadorRepository jugadorRepository;
    @Autowired private EtiquetaRepository etiquetaRepository;
    @Autowired private TorneoRepository torneoRepository;

    public List<GanadorView> ganadores(Long idTorneo) {
        List<GanadorView> lista = clasificacionRepository.verClasificacionNativa(idTorneo);

        lista.stream()
                .filter(v -> v.getPosicion() != null && v.getPosicion() == 1)
                .findFirst()
                .ifPresent(v -> {
                    Etiqueta et = etiquetaRepository.findByDescripcion("GanadorDeTorneo")
                            .orElseThrow(() -> new RuntimeException("No existe etiqueta GanadorDeTorneo"));

                    Jugador j = jugadorRepository.findById(v.getJugadorId())
                            .orElseThrow(() -> new RuntimeException("Jugador no encontrado"));

                    j.getEtiquetas().add(et);
                    jugadorRepository.save(j);
                });

        return lista;
    }
    public void repartoDinero(Long idTorneo) {
        Torneo torneo = (Torneo) torneoRepository.findById(idTorneo)
                .orElseThrow(() -> new RuntimeException("Torneo no encontrado"));

        double premio = torneo.getPremioTotal();

        List<GanadorView> clasif = clasificacionRepository.verClasificacionNativa(idTorneo);

        Etiqueta millonario = etiquetaRepository.findByDescripcion("Millonario")
                .orElseThrow(() -> new RuntimeException("No existe etiqueta Millonario"));

        for (GanadorView v : clasif) {
            int pos = v.getPosicion();

            double porcentaje =
                    (pos == 1) ? 0.50 : (pos == 2) ? 0.30 : (pos == 3) ? 0.20 : 0.0;

            if (porcentaje == 0.0) continue;

            Jugador j = jugadorRepository.findById(v.getJugadorId())
                    .orElseThrow(() -> new RuntimeException("Jugador no encontrado"));

            j.setDineroAcumulado(j.getDineroAcumulado() + premio * porcentaje);

            if (j.getDineroAcumulado() > 1_000_000) {
                j.getEtiquetas().add(millonario);
            }

            jugadorRepository.save(j);
        }
    }

}

