package com.generadoroficios.backend.controller;

import com.generadoroficios.backend.dto.OficioRequestDTO;
import com.generadoroficios.backend.service.WordGeneratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/oficios") // La ruta será: http://localhost:8080/api/oficios/generar
public class OficioController {

    @Autowired
    private WordGeneratorService wordGeneratorService;

    @PostMapping("/generar")
    public ResponseEntity<byte[]> generarOficio(@RequestBody OficioRequestDTO datos) {
        try {
            // 1. Llamamos al servicio mágico que genera el Word
            byte[] archivoWord = wordGeneratorService.generarOficio(datos);

            // 2. Configuramos las cabeceras para que el navegador lo descargue como archivo
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);

            // 3. Definimos el nombre del archivo (reemplazamos '/' por '_' para que sea un nombre de archivo válido)
            String nombreArchivo = "Oficio_" + datos.getFolio().replace("/", "_") + ".docx";
            headers.setContentDispositionFormData("attachment", nombreArchivo);

            // 4. Devolvemos el archivo con código de éxito 200 OK
            return new ResponseEntity<>(archivoWord, headers, HttpStatus.OK);

        } catch (Exception e) {
            System.err.println("Error al generar el oficio: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}