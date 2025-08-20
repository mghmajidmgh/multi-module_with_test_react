import { useEffect, useState } from "react";
import axios from "axios";
import { DataTable } from "primereact/datatable";
import { Column } from "primereact/column";

export default function Persons() {
    const [persons, setPersons] = useState([]);

    useEffect(() => {
        const token = localStorage.getItem("token");
        axios.get("http://localhost:8080/persons", {
            headers: { Authorization: `Bearer ${token}` }
        }).then(res => setPersons(res.data))
            .catch(() => window.location.href = "/auth/login");
    }, []);

    return (
        <div style={{ padding: 20 }}>
            <h2>Persons</h2>
            <DataTable value={persons}>
                <Column field="id" header="ID" />
                <Column field="name" header="Name" />
                <Column field="age" header="Age" />
            </DataTable>
        </div>
    );
}
