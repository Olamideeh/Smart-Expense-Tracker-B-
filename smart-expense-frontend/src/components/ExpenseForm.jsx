jsx
import { useState } from "react";
import axios from "axios";

function ExpenseForm() {
    const [expense, setExpense] = useState({
        title: "",
        amount: "",
        category: "",
        description: "",
    });

    const handleChange = (event) => {
        setExpense({
            ...expense,
            [event.target.name]: event.target.value,
        });
    };

    const handleSubmit = async (event) => {
        event.preventDefault();

        try {
            const response = await axios.post(
                "http://localhost:8080/api/expenses",
                expense
            );

            console.log("Expense created:", response.data);

            alert("Expense added successfully!");

            setExpense({
                title: "",
                amount: "",
                category: "",
                description: "",
            });
        } catch (error) {
            console.error("Error creating expense:", error);
            alert("Failed to create expense");
        }
    };

    return (
        <div>
            <h2>Add Expense</h2>

            <form onSubmit={handleSubmit}>
                <div>
                    <label>Title</label>
                    <input
                        type="text"
                        name="title"
                        value={expense.title}
                        onChange={handleChange}
                        placeholder="e.g. Food"
                    />
                </div>

                <div>
                    <label>Amount</label>
                    <input
                        type="number"
                        name="amount"
                        value={expense.amount}
                        onChange={handleChange}
                        placeholder="e.g. 5000"
                    />
                </div>

                <div>
                    <label>Category</label>
                    <input
                        type="text"
                        name="category"
                        value={expense.category}
                        onChange={handleChange}
                        placeholder="e.g. Food"
                    />
                </div>

                <div>
                    <label>Description</label>
                    <textarea
                        name="description"
                        value={expense.description}
                        onChange={handleChange}
                        placeholder="e.g. Dinner"
                    />
                </div>

                <button type="submit">
                    Add Expense
                </button>
            </form>
        </div>
    );
}

export default ExpenseForm;
