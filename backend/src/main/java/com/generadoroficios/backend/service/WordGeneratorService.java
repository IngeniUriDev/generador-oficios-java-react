package com.generadoroficios.backend.service;

import com.generadoroficios.backend.dto.OficioRequestDTO;
import com.generadoroficios.backend.entity.Delegacion;
import com.generadoroficios.backend.repository.DelegacionRepository;
import org.apache.poi.xwpf.usermodel.*;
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

        // 2. Determinar qué plantilla usar según el tipo de formato
        String nombrePlantilla;
        if ("B".equals(datos.getTipoFormato())) {
            nombrePlantilla = "/templates/plantillaB.docx";
        } else {
            nombrePlantilla = "/templates/plantillaA.docx";
        }

        // 3. Crear un "Diccionario" de reemplazo (Etiqueta -> Valor Real)
        Map<String, String> reemplazos = new HashMap<>();

        // Fecha y lugar (fijo para ambas plantillas)
        String fechaLugarCompleta = "San Antonio la Isla, Estado de México a " + datos.getFecha();
        reemplazos.put("{{fecha_lugar}}", fechaLugarCompleta);

        // Datos del delegado
        reemplazos.put("{{titulo_delegado}}", delegacion.getTituloDelegado());
        reemplazos.put("{{nombre_delegado}}", delegacion.getNombreDelegado());
        reemplazos.put("{{cargo_delegado}}", delegacion.getCargoDelegado());

        // Datos variables del formulario
        reemplazos.put("{{folio}}", datos.getFolio());
        reemplazos.put("{{oficio_referencia}}", datos.getOficioReferencia());
        reemplazos.put("{{oficio_dele}}", delegacion.getOficioDele());

        // Datos de la tabla (mismos nombres para ambas plantillas)
        reemplazos.put("{{num_inscripciones}}", datos.getNumInscripciones());
        reemplazos.put("{{importe_inscripciones}}", datos.getImporteInscripciones());
        reemplazos.put("{{num_certificados}}", datos.getNumCertificados());
        reemplazos.put("{{importe_certificados}}", datos.getImporteCertificados());
        reemplazos.put("{{total_autorizado}}", datos.getTotalAutorizado());

        // Datos del c.c.p.
        reemplazos.put("{{nombre_subcoordinador}}", delegacion.getNombreSubcoordinador());
        reemplazos.put("{{cargo_subcoordinador}}", delegacion.getCargoSubcoordinador());
        reemplazos.put("{{nombre_jefe_juridico}}", delegacion.getNombreJefeJuridico());
        reemplazos.put("{{cargo_jefe_juridico}}", delegacion.getCargoJefeJuridico());

        // 4. Leer la plantilla seleccionada desde la carpeta resources/templates
        InputStream templateStream = getClass().getResourceAsStream(nombrePlantilla);
        if (templateStream == null) {
            throw new RuntimeException("No se encontró la plantilla: " + nombrePlantilla);
        }

        XWPFDocument documento = new XWPFDocument(templateStream);

        // 5. Reemplazar texto en Párrafos normales
        for (XWPFParagraph parrafo : documento.getParagraphs()) {
            reemplazarEnParrafo(parrafo, reemplazos);
        }

        // 6. Reemplazar texto dentro de las Tablas
        for (XWPFTable tabla : documento.getTables()) {
            for (XWPFTableRow fila : tabla.getRows()) {
                for (XWPFTableCell celda : fila.getTableCells()) {
                    for (XWPFParagraph parrafo : celda.getParagraphs()) {
                        reemplazarEnParrafo(parrafo, reemplazos);
                    }
                }
            }
        }

        // 7. Guardar el documento modificado en memoria y devolverlo como arreglo de bytes
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        documento.write(out);
        documento.close();

        return out.toByteArray();
    }

    // Método para reemplazar texto en párrafos
    private void reemplazarEnParrafo(XWPFParagraph parrafo, Map<String, String> reemplazos) {
        List<XWPFRun> runs = parrafo.getRuns();
        if (runs == null || runs.isEmpty()) {
            return;
        }

        StringBuilder textoCompleto = new StringBuilder();
        for (XWPFRun run : runs) {
            String textoRun = run.getText(0);
            if (textoRun != null) {
                textoCompleto.append(textoRun);
            }
        }

        String textoParrafo = textoCompleto.toString();

        boolean huboCambios = false;
        for (Map.Entry<String, String> entry : reemplazos.entrySet()) {
            String etiqueta = entry.getKey();
            String valor = entry.getValue() != null ? entry.getValue() : "";

            if (textoParrafo.contains(etiqueta)) {
                textoParrafo = textoParrafo.replace(etiqueta, valor);
                huboCambios = true;
            }
        }

        if (huboCambios) {
            for (int i = runs.size() - 1; i >= 0; i--) {
                parrafo.removeRun(i);
            }

            XWPFRun nuevoRun = parrafo.createRun();
            nuevoRun.setText(textoParrafo);
        }
    }
}