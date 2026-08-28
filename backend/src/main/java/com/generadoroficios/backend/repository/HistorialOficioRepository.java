package com.generadoroficios.backend.repository;

import com.generadoroficios.backend.entity.HistorialOficio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HistorialOficioRepository extends JpaRepository<HistorialOficio, Long> {
}