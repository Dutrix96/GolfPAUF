package com.torneo.golf.repository;

import org.springframework.stereotype.Repository;

import java.lang.ScopedValue;

@Repository
public interface TorneoRepository {
    <T> ScopedValue<T> findById(Long idTorneo);
}
