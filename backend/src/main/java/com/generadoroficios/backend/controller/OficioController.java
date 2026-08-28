package com.generadoroficios.backend.controller;

import com.generadoroficios.backend.dto.OficioRequestDTO;
import com.generadoroficios.backend.entity.Delegacion;
import com.generadoroficios.backend.entity.HistorialOficio;
import com.generadoroficios.backend.repository.DelegacionRepository;
import com.generadoroficios.backend.repository.HistorialOficioRepository;
import com.generadoroficios.backend.service.WordGeneratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/oficios")
@CrossOrigin(origins = "http://localhost:5173")
public class OficioController {

    @Autowired
    private WordGeneratorService wordGeneratorService;

    @Autowired
    private DelegacionRepository delegacionRepository;

    @Autowired
    private HistorialOficioRepository historialRepository;

    @PostMapping("/generar")
    public ResponseEntity<byte[]> generarOficio(@RequestBody OficioRequestDTO datos) {
        try {
            // 1. Generar el Word
            byte[] archivoWord = wordGeneratorService.generarOficio(datos);

            // 2. Obtener datos de la delegación para el historial
            Delegacion delegacion = delegacionRepository.findById(datos.getDelegacionId()).orElse(null);

            // 3. Guardar en el historial
            HistorialOficio registro = new HistorialOficio();
            registro.setOficioReferencia(datos.getOficioReferencia());
            registro.setTipoFormato(datos.getTipoFormato());
            registro.setDelegacionNombre(delegacion != null ? delegacion.getNombreDelegacion() : "Desconocida");
            registro.setDelegadoNombre(delegacion != null ? delegacion.getNombreDelegado() : "Desconocido");
            registro.setFolioGenerado(datos.getFolio());
            registro.setTotalAutorizado(datos.getTotalAutorizado());

            historialRepository.save(registro);

            // 4. Devolver el archivo
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            String nombreArchivo = "Oficio_" + datos.getTipoFormato() + "_" + datos.getFolio().replace("/", "_") + ".docx";
            headers.setContentDispositionFormData("attachment", nombreArchivo);

            return new ResponseEntity<>(archivoWord, headers, HttpStatus.OK);

        } catch (Exception e) {
            System.err.println("Error al generar el oficio: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // Endpoint para obtener la lista del historial
    @GetMapping("/historial")
    public ResponseEntity<List<HistorialOficio>> obtenerHistorial() {
        // Ordenamos por fecha de generación, del más reciente al más antiguo
        List<HistorialOficio> historial = historialRepository.findAll();
        historial.sort((a, b) -> b.getFechaGeneracion().compareTo(a.getFechaGeneracion()));
        return ResponseEntity.ok(historial);
    }

    // Endpoint para editar el número de referencia (oficio_referencia)
    @PutMapping("/historial/{id}")
    public ResponseEntity<?> editarReferencia(@PathVariable Long id, @RequestBody String nuevaReferencia) {
        try {
            HistorialOficio registro = historialRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Registro no encontrado"));
            registro.setOficioReferencia(nuevaReferencia);
            historialRepository.save(registro);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al actualizar");
        }
    }
}