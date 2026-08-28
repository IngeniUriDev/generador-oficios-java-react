import { useState, useEffect } from 'react';
import { delegacionService, oficioService } from '../services/api';

function FormularioOficio({ tipoFormato, setTipoFormato }) {
    const [delegaciones, setDelegaciones] = useState([]);
    const [fechaRaw, setFechaRaw] = useState('');

    const [formData, setFormData] = useState({
        delegacionId: '',
        tipoFormato: 'A',
        fecha: '',
        folio: '',
        oficioReferencia: '',
        numInscripciones: '',
        importeInscripciones: '',
        numCertificados: '',
        importeCertificados: '',
        totalAutorizado: '',
    });
    const [cargando, setCargando] = useState(false);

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

    const handleChange = (e) => {
        const { name, value } = e.target;
        setFormData({ ...formData, [name]: value });
    };

    const handleFechaChange = (e) => {
        const rawDate = e.target.value;
        setFechaRaw(rawDate);

        if (!rawDate) {
            setFormData({ ...formData, fecha: '' });
            return;
        }

        const meses = ['enero', 'febrero', 'marzo', 'abril', 'mayo', 'junio', 'julio', 'agosto', 'septiembre', 'octubre', 'noviembre', 'diciembre'];
        const [anio, mes, dia] = rawDate.split('-');
        const mesNombre = meses[parseInt(mes) - 1];
        const fechaFormateada = `${parseInt(dia)} de ${mesNombre} del ${anio}`;
        setFormData({ ...formData, fecha: fechaFormateada });
    };

    const handleTipoFormatoChange = (tipo) => {
        setTipoFormato(tipo);
        setFormData({ ...formData, tipoFormato: tipo });
    };

    useEffect(() => {
        const inscripciones = parseFloat(formData.importeInscripciones?.replace(/[$,]/g, '')) || 0;
        const certificados = parseFloat(formData.importeCertificados?.replace(/[$,]/g, '')) || 0;
        const total = inscripciones + certificados;

        setFormData(prev => ({
            ...prev,
            totalAutorizado: `$${total.toLocaleString('en-US', { minimumFractionDigits: 2 })}`
        }));
    }, [formData.importeInscripciones, formData.importeCertificados]);

    const handleSubmit = async (e) => {
        e.preventDefault();
        setCargando(true);

        try {
            const response = await oficioService.generar(formData);
            const blob = new Blob([response.data], {
                type: 'application/vnd.openxmlformats-officedocument.wordprocessingml.document'
            });
            const url = window.URL.createObjectURL(blob);
            const link = document.createElement('a');
            link.href = url;
            link.download = `Oficio_${tipoFormato}_${formData.folio.replace(/\//g, '_')}.docx`;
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

            <div className="formato-selector">
                <button
                    type="button"
                    className={`formato-btn ${tipoFormato === 'A' ? 'activo' : ''}`}
                    onClick={() => handleTipoFormatoChange('A')}
                >
                    📄 Certificados e Inscripciones
                </button>
                <button
                    type="button"
                    className={`formato-btn ${tipoFormato === 'B' ? 'activo' : ''}`}
                    onClick={() => handleTipoFormatoChange('B')}
                >
                    📋 Escrituración Notarial y Usucapión
                </button>
            </div>

            <form onSubmit={handleSubmit} className="formulario">
                <div className="form-group">
                    <label htmlFor="delegacionId">Delegación:</label>
                    <select id="delegacionId" name="delegacionId" value={formData.delegacionId} onChange={handleChange} required>
                        <option value="">Seleccione una delegación</option>
                        {delegaciones.map((del) => (
                            <option key={del.id} value={del.id}>{del.nombreDelegacion}</option>
                        ))}
                    </select>
                </div>

                <div className="form-group">
                    <label htmlFor="fecha">Fecha del Oficio:</label>
                    <input
                        type="date"
                        id="fecha"
                        value={fechaRaw}
                        onChange={handleFechaChange}
                        required
                    />
                    {formData.fecha && (
                        <small style={{ color: '#28a745', fontSize: '0.85rem', marginTop: '4px', fontWeight: '600' }}>
                            ✓ Fecha formateada: {formData.fecha}
                        </small>
                    )}
                </div>

                <div className="form-row">
                    <div className="form-group">
                        <label htmlFor="folio">{tipoFormato === 'A' ? 'Delegacion:' : 'Delegacion:'}</label>
                        <input type="text" id="folio" name="folio" value={formData.folio} onChange={handleChange} placeholder="Folio Delegacion" required />
                    </div>
                    <div className="form-group">
                        <label htmlFor="oficioReferencia">{tipoFormato === 'A' ? 'Minutario:' : 'Minutario:'}</label>
                        <input type="text" id="oficioReferencia" name="oficioReferencia" value={formData.oficioReferencia} onChange={handleChange} placeholder="Folio Minutario" required />
                    </div>
                </div>

                <fieldset className="fieldset">
                    <legend>{tipoFormato === 'A' ? 'Inscripciones' : 'Escrituración Notarial'}</legend>
                    <div className="form-row">
                        <div className="form-group">
                            <label>Cantidad:</label>
                            <input type="number" name="numInscripciones" value={formData.numInscripciones} onChange={handleChange} required />
                        </div>
                        <div className="form-group">
                            <label>Importe:</label>
                            <input type="text" name="importeInscripciones" value={formData.importeInscripciones} onChange={handleChange} placeholder="$0.00" required />
                        </div>
                    </div>
                </fieldset>

                <fieldset className="fieldset">
                    <legend>{tipoFormato === 'A' ? 'Certificados' : 'Juicio Ordinario de Usucapión'}</legend>
                    <div className="form-row">
                        <div className="form-group">
                            <label>Cantidad:</label>
                            <input type="number" name="numCertificados" value={formData.numCertificados} onChange={handleChange} required />
                        </div>
                        <div className="form-group">
                            <label>Importe:</label>
                            <input type="text" name="importeCertificados" value={formData.importeCertificados} onChange={handleChange} placeholder="$0.00" required />
                        </div>
                    </div>
                </fieldset>

                <div className="form-group">
                    <label>Total Autorizado:</label>
                    <input type="text" value={formData.totalAutorizado} readOnly className="readonly" />
                </div>

                {/* AQUÍ ESTABA EL ERROR: Asegúrate de que esta línea esté exactamente así, con las comillas invertidas (`) */}
                <button type="submit" disabled={cargando} className="btn-generar">
                    {cargando ? 'Generando documento...' : `📥 Generar Oficio ${tipoFormato}`}
                </button>
            </form>
        </div>
    );
}

export default FormularioOficio;