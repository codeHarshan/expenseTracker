import React, { useEffect, useState } from "react";
import api from "../api/axiosConfig";

const ExpenseList = ({ refresh }) => {
  const [expenses, setExpenses] = useState([]);

  useEffect(() => {
    api.get("/expenses")
      .then((res) => setExpenses(res.data))
      .catch((err) => console.error("Error fetching expenses:", err));
  }, [refresh]);

  return (
    <div className="expense-list">
      <h2>Expense List</h2>
      <table>
        <thead>
          <tr>
            <th>Amount</th>
            <th>Description</th>
            <th>Category</th>
            <th>Date</th>
          </tr>
        </thead>
        <tbody>
          {expenses.map((exp) => (
            <tr key={exp.id}>
              <td>₹{exp.amount}</td>
              <td>{exp.description}</td>
              <td>{exp.category?.name}</td>
              <td>{exp.date}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
};

export default ExpenseList;
