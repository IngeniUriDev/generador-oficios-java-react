import { useState, useEffect } from 'react';
import axios from 'axios';

function HistorialOficios() {
    const [historial, setHistorial] = useState([]);
    const [editandoId, setEditandoId] = useState(null);
    const [nuevaReferencia, setNuevaReferencia] = useState('');

    useEffect(() => {
        cargarHistorial();
    }, []);

    const cargarHistorial = async () => {
        try {
            const response = await axios.get('http://localhost:8080/api/oficios/historial');
            setHistorial(response.data);
        } catch (error) {
            console.error('Error al cargar historial:', error);
        }
    };

    const iniciarEdicion = (registro) => {
        setEditandoId(registro.id);
        setNuevaReferencia(registro.oficioReferencia);
    };

    const guardarEdicion = async (id) => {
        try {
            await axios.put(`http://localhost:8080/api/oficios/historial/${id}`, nuevaReferencia, {
                headers: { 'Content-Type': 'text/plain' }
            });
            setEditandoId(null);
            cargarHistorial();
            alert('Número de referencia actualizado correctamente');
        } catch (error) {
            alert('Error al actualizar. Verifica que el nuevo número no esté duplicado.');
        }
    };

    return (
        <div className="container historial-container">
            <h1>📋 Historial de Oficios Generados</h1>

            <div className="tabla-responsive">
                <table className="tabla-historial">
                    <thead>
                    <tr>
                        <th className="col-fecha">Fecha</th>
                        <th className="col-delegacion">Delegación</th>
                        <th className="col-delegado">Delegado</th>
                        <th className="col-referencia">ID / No. Referencia</th>
                        <th className="col-folio">Folio Generado</th>
                        <th className="col-total">Total</th>
                        <th className="col-acciones">Acciones</th>
                    </tr>
                    </thead>
                    <tbody>
                    {historial.map((reg) => (
                        <tr key={reg.id}>
                            <td className="col-fecha">
                                {new Date(reg.fechaGeneracion).toLocaleDateString('es-MX')}
                            </td>
                            <td className="col-delegacion">
                                <strong>{reg.delegacionNombre}</strong>
                            </td>
                            <td className="col-delegado">
                                {reg.delegadoNombre}
                            </td>
                            <td className="col-referencia">
                                {editandoId === reg.id ? (
                                    <input
                                        type="text"
                                        value={nuevaReferencia}
                                        onChange={(e) => setNuevaReferencia(e.target.value)}
                                        className="input-edicion"
                                    />
                                ) : (
                                    <span className="badge-referencia">{reg.oficioReferencia}</span>
                                )}
                            </td>
                            <td className="col-folio">{reg.folioGenerado}</td>
                            <td className="col-total monto">{reg.totalAutorizado}</td>
                            <td className="col-acciones">
                                {editandoId === reg.id ? (
                                    <div className="acciones-edicion">
                                        <button onClick={() => guardarEdicion(reg.id)} className="btn-guardar" title="Guardar">💾</button>
                                        <button onClick={() => setEditandoId(null)} className="btn-cancelar" title="Cancelar">❌</button>
                                    </div>
                                ) : (
                                    <button onClick={() => iniciarEdicion(reg)} className="btn-editar">✏️ Editar</button>
                                )}
                            </td>
                        </tr>
                    ))}
                    </tbody>
                </table>
                {historial.length === 0 && <p className="sin-datos">No hay oficios generados aún.</p>}
            </div>
        </div>
    );
}

export default HistorialOficios;