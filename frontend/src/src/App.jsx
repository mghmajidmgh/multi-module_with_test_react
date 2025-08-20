import React from "react";
import { BrowserRouter, Routes, Route } from "react-router-dom";

function App() {
    return (
        <div style={{ padding: "2rem" }}>
            <h2>PrimeReact 2 + Spring Boot Demo</h2>
            <BrowserRouter>
                <Routes>
                    <Route path="/" element={<Home/>} />
                    <Route path="/login" element={<Login/>} />
                    <Route path="/persons" element={<Persons/>} />
                </Routes>
            </BrowserRouter>
        </div>
    );
}

export default App;
