import { useState, useEffect } from 'react';
import { delegacionService, oficioService } from '../services/api';

function FormularioOficio() {
    const [delegaciones, setDelegaciones] = useState([]);
    const [formData, setFormData] = useState({
        delegacionId: '',
        fechaLugar: '',
        folio: '',
        oficioReferencia: '',
        numInscripciones: '',
        importeInscripciones: '',
        numCertificados: '',
        importeCertificados: '',
        totalAutorizado: '',
    });
    const [cargando, setCargando] = useState(false);

    // Cargar delegaciones al iniciar
    useEffect(() => {
        const cargarDelegaciones = async () => {
            try {
                const data = await delegacionService.obtenerTodas();
                setDelegaciones(data);
            } catch (error) {
                console.error('Error al cargar delegaciones:', error);
            }
        };
        cargarDelegaciones();
    }, []);

    // Manejar cambios en los inputs
    const handleChange = (e) => {
        const { name, value } = e.target;
        setFormData({
            ...formData,
            [name]: value,
        });
    };

    // Calcular totales automáticamente
    useEffect(() => {
        const inscripciones = parseFloat(formData.importeInscripciones.replace(/[$,]/g, '')) || 0;
        const certificados = parseFloat(formData.importeCertificados.replace(/[$,]/g, '')) || 0;
        const total = inscripciones + certificados;

        setFormData(prev => ({
            ...prev,
            totalAutorizado: `$${total.toLocaleString('en-US', { minimumFractionDigits: 2 })}`
        }));
    }, [formData.importeInscripciones, formData.importeCertificados]);

    // Enviar formulario
    const handleSubmit = async (e) => {
        e.preventDefault();
        setCargando(true);

        try {
            const response = await oficioService.generar(formData);

            // Crear blob y descargar el archivo
            const blob = new Blob([response.data], {
                type: 'application/vnd.openxmlformats-officedocument.wordprocessingml.document'
            });

            const url = window.URL.createObjectURL(blob);
            const link = document.createElement('a');
            link.href = url;
            link.download = `Oficio_${formData.folio.replace(/\//g, '_')}.docx`;
            link.click();

            alert('¡Oficio generado exitosamente!');
        } catch (error) {
            console.error('Error al generar oficio:', error);
            alert('Error al generar el oficio. Verifica los datos.');
        } finally {
            setCargando(false);
        }
    };

    return (
        <div className="container">
            <h1>Generador de Oficios</h1>

            <form onSubmit={handleSubmit} className="formulario">
                {/* Delegación */}
                <div className="form-group">
                    <label htmlFor="delegacionId">Delegación:</label>
                    <select
                        id="delegacionId"
                        name="delegacionId"
                        value={formData.delegacionId}
                        onChange={handleChange}
                        required
                    >
                        <option value="">Seleccione una delegación</option>
                        {delegaciones.map((del) => (
                            <option key={del.id} value={del.id}>
                                {del.nombreDelegacion}
                            </option>
                        ))}
                    </select>
                </div>

                {/* Fecha y Lugar */}
                <div className="form-group">
                    <label htmlFor="fechaLugar">Fecha y Lugar:</label>
                    <input
                        type="text"
                        id="fechaLugar"
                        name="fechaLugar"
                        value={formData.fechaLugar}
                        onChange={handleChange}
                        placeholder="Ej: San Antonio la Isla, Estado de México a 28 de Agosto de 2026"
                        required
                    />
                </div>

                {/* Folio */}
                <div className="form-group">
                    <label htmlFor="folio">Folio:</label>
                    <input
                        type="text"
                        id="folio"
                        name="folio"
                        value={formData.folio}
                        onChange={handleChange}
                        placeholder="Ej: 230C0101050000L/3397/2026"
                        required
                    />
                </div>

                {/* Oficio de Referencia */}
                <div className="form-group">
                    <label htmlFor="oficioReferencia">Oficio de Referencia:</label>
                    <input
                        type="text"
                        id="oficioReferencia"
                        name="oficioReferencia"
                        value={formData.oficioReferencia}
                        onChange={handleChange}
                        placeholder="Ej: 1165"
                        required
                    />
                </div>

                {/* Sección de Inscripciones */}
                <fieldset className="fieldset">
                    <legend>Inscripciones</legend>
                    <div className="form-group">
                        <label htmlFor="numInscripciones">Número de Trámites:</label>
                        <input
                            type="number"
                            id="numInscripciones"
                            name="numInscripciones"
                            value={formData.numInscripciones}
                            onChange={handleChange}
                            required
                        />
                    </div>
                    <div className="form-group">
                        <label htmlFor="importeInscripciones">Importe:</label>
                        <input
                            type="text"
                            id="importeInscripciones"
                            name="importeInscripciones"
                            value={formData.importeInscripciones}
                            onChange={handleChange}
                            placeholder="Ej: $220.00"
                            required
                        />
                    </div>
                </fieldset>

                {/* Sección de Certificados */}
                <fieldset className="fieldset">
                    <legend>Certificados</legend>
                    <div className="form-group">
                        <label htmlFor="numCertificados">Número de Trámites:</label>
                        <input
                            type="number"
                            id="numCertificados"
                            name="numCertificados"
                            value={formData.numCertificados}
                            onChange={handleChange}
                            required
                        />
                    </div>
                    <div className="form-group">
                        <label htmlFor="importeCertificados">Importe:</label>
                        <input
                            type="text"
                            id="importeCertificados"
                            name="importeCertificados"
                            value={formData.importeCertificados}
                            onChange={handleChange}
                            placeholder="Ej: $18,971.00"
                            required
                        />
                    </div>
                </fieldset>

                {/* Total Autorizado (solo lectura) */}
                <div className="form-group">
                    <label htmlFor="totalAutorizado">Total Autorizado:</label>
                    <input
                        type="text"
                        id="totalAutorizado"
                        name="totalAutorizado"
                        value={formData.totalAutorizado}
                        readOnly
                        className="readonly"
                    />
                </div>

                {/* Botón de envío */}
                <button type="submit" disabled={cargando} className="btn-generar">
                    {cargando ? 'Generando...' : '📄 Generar Oficio'}
                </button>
            </form>
        </div>
    );
}

export default FormularioOficio;