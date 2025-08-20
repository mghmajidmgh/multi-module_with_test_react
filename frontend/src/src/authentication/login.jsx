import { useState } from "react";
import axios from "axios";
import { InputText } from "primereact/inputtext";
import { Button } from "primereact/button";

export default function Login() {
    const [username, setUser] = useState("");
    const [password, setPass] = useState("");

    const handleLogin = async () => {
        try {
            const res = await axios.post("http://localhost:8080/auth/login", { username, password });
            localStorage.setItem("token", res.data.token);
            window.location.href = "/persons";
        } catch {
            alert("Invalid credentials");
        }
    };

    return (
        <div style={{ padding: 20 }}>
            <h2>Login</h2>
            <InputText placeholder="Username" value={username} onChange={e => setUser(e.target.value)} /><br/><br/>
            <InputText type="password" placeholder="Password" value={password} onChange={e => setPass(e.target.value)} /><br/><br/>
            <Button label="Login" onClick={handleLogin} />
        </div>
    );
}
