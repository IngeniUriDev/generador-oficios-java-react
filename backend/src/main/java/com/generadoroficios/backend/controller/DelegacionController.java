package com.generadoroficios.backend.controller;

import com.generadoroficios.backend.entity.Delegacion;
import com.generadoroficios.backend.repository.DelegacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController // Indica que esta clase responderá peticiones web (API REST)
@RequestMapping("/api/delegaciones") // La ruta base para este controlador
public class DelegacionController {

    @Autowired // Spring inyecta automáticamente el repositorio aquí
    private DelegacionRepository delegacionRepository;

    @GetMapping // Responde a peticiones GET (ej: http://localhost:8080/api/delegaciones)
    public ResponseEntity<List<Delegacion>> obtenerTodas() {
        // findAll() es un método que heredamos de JpaRepository
        List<Delegacion> delegaciones = delegacionRepository.findAll();
        return ResponseEntity.ok(delegaciones);
    }
}