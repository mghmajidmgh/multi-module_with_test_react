import { Card } from "primereact/card";
import { Button } from "primereact/button";

export default function Home() {
    return (
        <div className="p-m-4" style={{ display: "flex", justifyContent: "center", marginTop: "2rem" }}>
            <Card title="Welcome" style={{ width: "30rem" }} className="shadow-2">
                <p className="m-0">
                    This is the <strong>Home Page</strong>.
                    You can navigate to login and see the list of persons after logging in.
                </p>

                <div style={{ marginTop: "1.5rem", display: "flex", gap: "1rem" }}>
                    <Button label="Login" icon="pi pi-sign-in" onClick={() => window.location.href = "/login"} />
                    <Button label="View Persons" icon="pi pi-users" onClick={() => window.location.href = "/persons"} />
                </div>
            </Card>
        </div>
    );
}
