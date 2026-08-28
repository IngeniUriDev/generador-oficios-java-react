import { useState } from 'react';
import { BrowserRouter as Router, Routes, Route, Link } from 'react-router-dom';
import FormularioOficio from './components/FormularioOficio';
import HistorialOficios from './components/HistorialOficios';
import './App.css';

function App() {
    const [tipoFormato, setTipoFormato] = useState('A');

    return (
        <Router>
            <div className={`App ${tipoFormato === 'A' ? 'bg-formato-a' : 'bg-formato-b'}`}>
                {/* Barra de navegación superior */}
                <nav className="navbar">
                    <div className="nav-brand">🏛️ Generador de Oficios IMVIS</div>
                    <div className="nav-links">
                        <Link to="/" className="nav-link">📝 Generar Nuevo</Link>
                        <Link to="/historial" className="nav-link">📋 Historial y Edición</Link>
                    </div>
                </nav>

                <Routes>
                    <Route path="/" element={<FormularioOficio tipoFormato={tipoFormato} setTipoFormato={setTipoFormato} />} />
                    <Route path="/historial" element={<HistorialOficios />} />
                </Routes>
            </div>
        </Router>
    );
}

export default App;