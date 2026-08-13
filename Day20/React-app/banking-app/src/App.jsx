import { useState } from 'react'
import { BrowserRouter, Routes, Route } from 'react-router-dom'; import './App.css'
import Home from './pages/Home'
import About from './pages/About'
import Account from './pages/Account'
import Api from './Components/Api'


function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path='/' element={<Home />}></Route>
        <Route path='/About' element={<About />}></Route>
        <Route path='/Account' element={<Account />}></Route>
        <Route path='/Api' element={<Api />}></Route>
      </Routes>

    </BrowserRouter>
  )
}

export default App
