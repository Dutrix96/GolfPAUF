package com.torneo.golf.repository;

import com.torneo.golf.model.Clasificacion;
import com.torneo.golf.view.GanadorView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ClasificacionRepository extends JpaRepository<Clasificacion, Long> {

    @Query(value = """
    SELECT j.id AS jugadorId,
                         j.nombre AS nombre,
                         j.apellidos AS apellidos,
                         j.handicap AS handicap,
                         c.posicion AS posicion,
                         t.nombre AS nombreTorneo
                  FROM golf.clasificaciones c
                  JOIN golf.jugadores j ON j.id = c.jugador_id
                  JOIN golf.torneos t ON t.id = c.torneo_id
                  WHERE c.torneo_id = t.id AND c.posicion = 1
                  ORDER BY c.posicion ASC
  """, nativeQuery = true)
    List<GanadorView> verClasificacionNativa(@Param("idTorneo") Long idTorneo);

    @Query(value="SELECT * FROM clasificaciones WHERE jugador_id = :idJugador AND torneo_id = :idTorneo", nativeQuery = true)
    Clasificacion buscarPorJugadorYTorneo(@Param("idJugador") Long idJugador, @Param("idTorneo") Long idTorneo);
}

