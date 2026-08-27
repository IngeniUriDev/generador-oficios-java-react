package com.generadoroficios.backend.repository;

import com.generadoroficios.backend.entity.Delegacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Le dice a Spring que esto es un componente de acceso a datos
public interface DelegacionRepository extends JpaRepository<Delegacion, Long> {
    // ¡Magia de Spring Data JPA!
    // Al heredar de JpaRepository, ya tienes métodos como save(), findAll(), findById()
    // sin escribir ni una sola línea de código SQL.
}