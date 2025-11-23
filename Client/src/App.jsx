import { useState } from 'react'

import Navbar from './components/Navbar';
import Operaciones from './modules/operaciones/Operaciones';
import 'bootstrap/dist/css/bootstrap.min.css';

function App() {
  return (
    <>
      <div>
      <Navbar />
      <div className="content">
        <Operaciones />
      </div>
    </div>
    </>
  )
}

export default App
