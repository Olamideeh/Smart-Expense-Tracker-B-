import { useState } from "react";
import api from "../services/api";

function Register() {

    const [formData, setFormData] = useState({
        fullName: "",
        email: "",
        password: ""
    });

    const [message, setMessage] = useState("");
    const [error, setError] = useState("");

    const handleChange = (e) => {
        setFormData({
            ...formData,
            [e.target.name]: e.target.value
        });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();

        setMessage("");
        setError("");

        try {

            const response = await api.post(
                "/auth/register",
                formData
            );

            console.log(response.data);

            setMessage("Account created successfully!");

            setFormData({
                fullName: "",
                email: "",
                password: ""
            });

        } catch (error) {

            console.error(error);

            if (error.response) {
                setError(
                    error.response.data.message ||
                    "Registration failed"
                );
            } else {
                setError("Unable to connect to server");
            }
        }
    };

    return (
        <div>
            <h1>Create Account</h1>

            {message && <p>{message}</p>}

            {error && <p>{error}</p>}

            <form onSubmit={handleSubmit}>

                <div>
                    <label>Full Name</label>

                    <input
                        type="text"
                        name="fullName"
                        value={formData.fullName}
                        onChange={handleChange}
                        placeholder="Enter your full name"
                    />
                </div>

                <div>
                    <label>Email</label>

                    <input
                        type="email"
                        name="email"
                        value={formData.email}
                        onChange={handleChange}
                        placeholder="Enter your email"
                    />
                </div>

                <div>
                    <label>Password</label>

                    <input
                        type="password"
                        name="password"
                        value={formData.password}
                        onChange={handleChange}
                        placeholder="Enter your password"
                    />
                </div>

                <button type="submit">
                    Create Account
                </button>

            </form>
        </div>
    );
}

export default Register;