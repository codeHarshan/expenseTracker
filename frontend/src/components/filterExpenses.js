import React, { useEffect, useState } from "react";
import api from "../api/axiosConfig";

function FilterExpenses() {
  const [categories, setCategories] = useState([]);
  const [expenses, setExpenses] = useState([]);
  const [filters, setFilters] = useState({
    year: "",
    month: "",
    date: "",
    categoryId: "",
  });

  useEffect(() => {
    loadCategories();
  }, []);

  const loadCategories = async () => {
    try {
      const response = await api.get("/categories");
      setCategories(response.data);
    } catch (error) {
      console.error("Error loading categories:", error);
    }
  };

  const handleFilterChange = (e) => {
    setFilters({ ...filters, [e.target.name]: e.target.value });
  };

  const applyFilter = async () => {
    try {
      const params = new URLSearchParams();

      if (filters.year) params.append("year", filters.year);
      if (filters.month) params.append("month", filters.month);
      if (filters.date) params.append("date", filters.date);
      if (filters.categoryId) params.append("categoryId", filters.categoryId);

      const response = await api.get(`/expenses/filter?${params.toString()}`);
      setExpenses(response.data);
    } catch (error) {
      console.error("Error filtering expenses:", error);
    }
  };

  return (
    <div style={{ padding: "20px" }}>
      <h2>Filter Expenses</h2>

      <div style={{ display: "flex", gap: "10px", marginBottom: "15px" }}>
        <select name="month" value={filters.month} onChange={handleFilterChange}>
          <option value="">Select Month</option>
          {[...Array(12)].map((_, i) => (
            <option key={i + 1} value={i + 1}>
              {new Date(0, i).toLocaleString("default", { month: "long" })}
            </option>
          ))}
        </select>

        <select
  name="year"
  value={filters.year}
  onChange={handleFilterChange}
>
  <option value="">Select Year</option>
  {Array.from({ length: 50 }, (_, i) => new Date().getFullYear() - i).map((y) => (
    <option key={y} value={y}>
      {y}
    </option>
  ))}
</select>


        <input
          type="date"
          name="date"
          value={filters.date}
          onChange={handleFilterChange}
        />

        <select
          name="categoryId"
          value={filters.categoryId}
          onChange={handleFilterChange}
        >
          <option value="">Select Category</option>
          {categories.map((cat) => (
            <option key={cat.id} value={cat.id}>
              {cat.name}
            </option>
          ))}
        </select>

        <button onClick={applyFilter}>Filter</button>
      </div>

      <table border="1" cellPadding="10" style={{ width: "100%" }}>
        <thead>
          <tr>
            <th>Date</th>
            <th>Description</th>
            <th>Category</th>
            <th>Amount</th>
          </tr>
        </thead>
        <tbody>
          {expenses.length === 0 ? (
            <tr>
              <td colSpan="4" align="center">
                No expenses found
              </td>
            </tr>
          ) : (
            expenses.map((e) => (
              <tr key={e.id}>
                <td>{e.date}</td>
                <td>{e.description}</td>
                <td>{e.category?.name}</td>
                <td>{e.amount}</td>
              </tr>
            ))
          )}
        </tbody>
      </table>
    </div>
  );
}

export default FilterExpenses;
