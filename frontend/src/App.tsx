import './App.css'
import { BrowserRouter, Routes, Route } from 'react-router-dom'
import { ToastContainer } from 'react-toastify'

import Login from './pages/Login';
import Register from './pages/Register';
import Products from './pages/Products';

function App() {

  return <BrowserRouter>
    <Routes>
      <Route path='/login' element={<Login />} />
      <Route path='/register' element={<Register />} />
      <Route path='/products' element={<Products />} />
    </Routes>
    <ToastContainer position='top-right' autoClose={3000}/>
  </BrowserRouter>
}

export default App;