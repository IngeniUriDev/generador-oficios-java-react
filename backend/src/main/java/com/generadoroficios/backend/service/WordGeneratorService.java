package com.generadoroficios.backend.service;

import com.generadoroficios.backend.dto.OficioRequestDTO;
import com.generadoroficios.backend.entity.Delegacion;
import com.generadoroficios.backend.repository.DelegacionRepository;
import org.apache.poi.xwpf.usermodel.*;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTR;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class WordGeneratorService {

    @Autowired
    private DelegacionRepository delegacionRepository;

    public byte[] generarOficio(OficioRequestDTO datos) throws Exception {
        // 1. Obtener los datos fijos de la delegación seleccionada desde la BD
        Delegacion delegacion = delegacionRepository.findById(datos.getDelegacionId())
                .orElseThrow(() -> new RuntimeException("Delegación no encontrada"));

        // 2. Crear un "Diccionario" de reemplazo (Etiqueta -> Valor Real)
        Map<String, String> reemplazos = new HashMap<>();
        reemplazos.put("{{fecha_lugar}}", datos.getFechaLugar());
        reemplazos.put("{{folio}}", datos.getFolio());
        reemplazos.put("{{titulo_delegado}}", delegacion.getTituloDelegado());
        reemplazos.put("{{nombre_delegado}}", delegacion.getNombreDelegado());
        reemplazos.put("{{cargo_delegado}}", delegacion.getCargoDelegado());
        reemplazos.put("{{oficio_referencia}}", datos.getOficioReferencia());
        reemplazos.put("{{num_inscripciones}}", datos.getNumInscripciones());
        reemplazos.put("{{importe_inscripciones}}", datos.getImporteInscripciones());
        reemplazos.put("{{num_certificados}}", datos.getNumCertificados());
        reemplazos.put("{{importe_certificados}}", datos.getImporteCertificados());
        reemplazos.put("{{total_autorizado}}", datos.getTotalAutorizado());
        reemplazos.put("{{nombre_subcoordinador}}", delegacion.getNombreSubcoordinador());
        reemplazos.put("{{cargo_subcoordinador}}", delegacion.getCargoSubcoordinador());
        reemplazos.put("{{nombre_jefe_juridico}}", delegacion.getNombreJefeJuridico());
        reemplazos.put("{{cargo_jefe_juridico}}", delegacion.getCargoJefeJuridico());

        // 3. Leer la plantilla desde la carpeta resources/templates
        InputStream templateStream = getClass().getResourceAsStream("/templates/plantilla.docx");
        if (templateStream == null) {
            throw new RuntimeException("No se encontró la plantilla.docx en resources/templates");
        }

        XWPFDocument documento = new XWPFDocument(templateStream);

        // 4. Reemplazar texto en Párrafos normales
        for (XWPFParagraph parrafo : documento.getParagraphs()) {
            reemplazarEnParrafo(parrafo, reemplazos);
        }

        // 5. Reemplazar texto dentro de las Tablas
        for (XWPFTable tabla : documento.getTables()) {
            for (XWPFTableRow fila : tabla.getRows()) {
                for (XWPFTableCell celda : fila.getTableCells()) {
                    for (XWPFParagraph parrafo : celda.getParagraphs()) {
                        reemplazarEnParrafo(parrafo, reemplazos);
                    }
                }
            }
        }

        // 6. Guardar el documento modificado en memoria y devolverlo como arreglo de bytes
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        documento.write(out);
        documento.close();

        return out.toByteArray();
    }

    // Método MEJORADO para reemplazar texto en párrafos
    private void reemplazarEnParrafo(XWPFParagraph parrafo, Map<String, String> reemplazos) {
        // Paso 1: Obtener todos los runs del párrafo
        List<XWPFRun> runs = parrafo.getRuns();
        if (runs == null || runs.isEmpty()) {
            return;
        }

        // Paso 2: Reconstruir el texto completo del párrafo
        StringBuilder textoCompleto = new StringBuilder();
        for (XWPFRun run : runs) {
            String textoRun = run.getText(0);
            if (textoRun != null) {
                textoCompleto.append(textoRun);
            }
        }

        String textoParrafo = textoCompleto.toString();

        // Paso 3: Reemplazar todas las etiquetas en el texto completo
        boolean huboCambios = false;
        for (Map.Entry<String, String> entry : reemplazos.entrySet()) {
            String etiqueta = entry.getKey();
            String valor = entry.getValue() != null ? entry.getValue() : "";

            if (textoParrafo.contains(etiqueta)) {
                textoParrafo = textoParrafo.replace(etiqueta, valor);
                huboCambios = true;
            }
        }

        // Paso 4: Si hubo cambios, actualizar el párrafo
        if (huboCambios) {
            // Limpiar todos los runs existentes
            for (int i = runs.size() - 1; i >= 0; i--) {
                parrafo.removeRun(i);
            }

            // Crear un nuevo run con el texto completo reemplazado
            XWPFRun nuevoRun = parrafo.createRun();
            nuevoRun.setText(textoParrafo);
        }
    }
}