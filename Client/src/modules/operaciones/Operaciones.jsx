import React, { useState } from 'react';
import axios from 'axios';

const ENV = import.meta.env;

const API_URL = `${ENV.VITE_API_PROTOCOL}://${ENV.VITE_API_HOST}:${ENV.VITE_API_PORT}${ENV.VITE_API_BASE}`;

const apiClient = axios.create({
  baseURL: API_URL,

});

const Operaciones = () => {

const [formulario, setFormulario] = useState({
  num1: '',
  num2: '',
});

const [resultado, setResultado] = useState(null);

const handleChange = (e) => {
  setFormulario({
    ...formulario,
    [e.target.name]: e.target.value,
  });
};

 const handleSumar = async (e) => {
  e.preventDefault();
  
  try {
    const response = await apiClient.post('/operaciones/sumar', {
          num1: Number(formulario.num1),
          num2: Number(formulario.num2),
      });

    const data = response.data;

    if(data.success){
      setResultado(data.resultado);
    }else{
        alert(`Error en el servidor: ${data.mensaje}`);
    }

  } catch (error) {
    console.log('Error al conectar: ', error);
    alert('Error al conectar con el servidor.');
    
  }
};

return (
    <div className="container">
      <div className="card shadow p-4" style={{ maxWidth: '500px', margin: '0 auto' }}>
        <h3 className="text-center mb-4">Calculadora SpringBoot</h3>
        
        <form onSubmit={handleSumar}>
          <div className="mb-3">
            <label className="form-label">Número 1:</label>
            <input
              type="number"
              className="form-control"
              name="num1"
              value={formulario.num1}
              onChange={handleChange}
              required
            />
          </div>

          <div className="mb-3">
            <label className="form-label">Número 2:</label>
            <input
              type="number"
              className="form-control"
              name="num2"
              value={formulario.num2}
              onChange={handleChange}
              required
            />
          </div>

          <button type="submit" className="btn btn-primary w-100">
            Sumar
          </button>
        </form>

        {resultado !== null && (
          <div className="alert alert-success mt-4 text-center">
            <h4>Resultado: {resultado}</h4>
          </div>
        )}
      </div>
    </div>
  );
};

export default Operaciones;