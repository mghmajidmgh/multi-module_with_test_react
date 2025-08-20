import React from "react";
import { BrowserRouter, Routes, Route } from "react-router-dom";
import Home from "./components/home.jsx";
import Login from "./authentication/login.jsx";
import Persons from "./components/persons.jsx";

function App() {

    return (
        <div style={{ padding: "2rem" }}>
            <h2>PrimeReact 3 + Spring Boot Demo</h2>
            <BrowserRouter>
                <Routes>
                    <Route path="/" element={<Home/>} />
                    <Route path="/auth/login" element={<Login/>} />
                    <Route path="/persons" element={<Persons/>} />
                </Routes>
            </BrowserRouter>
        </div>
    );
}

export default App;
