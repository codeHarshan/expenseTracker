import React, { useEffect, useState } from "react";
import api from "../api/axiosConfig";

const AddExpense = ({ onExpenseAdded }) => {
  const [categories, setCategories] = useState([]);
  const [expense, setExpense] = useState({
    amount: "",
    description: "",
    date: "",
    categoryId: "",
  });

  // fetch all categories
  useEffect(() => {
    api.get("/categories")
      .then((res) => setCategories(res.data))
      .catch((err) => console.error("Error fetching categories:", err));
  }, []);

  const handleChange = (e) => {
    setExpense({
      ...expense,
      [e.target.name]: e.target.value,
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    if (!expense.amount || !expense.categoryId || !expense.date) {
      alert("Please fill all required fields");
      return;
    }

    try {
      const newExpense = {
        amount: parseFloat(expense.amount),
        description: expense.description,
        date: expense.date,
        category: { id: parseInt(expense.categoryId) },
      };

      await api.post("/expenses", newExpense);
      alert("Expense added successfully");
      setExpense({ amount: "", description: "", date: "", categoryId: "" });
      onExpenseAdded();
    } catch (err) {
      console.error("Error adding expense:", err);
      alert("Failed to add expense");
    }
  };

  return (
    <div className="add-expense">
      <h2>Add Expense</h2>
      <form onSubmit={handleSubmit}>
        <input
          type="number"
          name="amount"
          placeholder="Amount"
          value={expense.amount}
          onChange={handleChange}
          required
        />

        <input
          type="text"
          name="description"
          placeholder="Description"
          value={expense.description}
          onChange={handleChange}
        />

        <input
          type="date"
          name="date"
          value={expense.date}
          onChange={handleChange}
          required
        />

        <select
          name="categoryId"
          value={expense.categoryId}
          onChange={handleChange}
          required
        >
          <option value="">Select Category</option>
          {categories.map((cat) => (
            <option key={cat.id} value={cat.id}>
              {cat.name}
            </option>
          ))}
        </select>

        <button type="submit">Add Expense</button>
      </form>
    </div>
  );
};

export default AddExpense;
