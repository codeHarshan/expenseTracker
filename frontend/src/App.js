import React, { useState } from "react";
import Sidebar from "./sideBar.js";
import AddExpense from "./components/AddExpenses.js";
import ExpenseList from "./components/ExpensesList.js";
import FilterExpenses from "./components/filterExpenses.js";
import "./App.css";

function App() {
  const [activeTab, setActiveTab] = useState("add");
  const [refresh, setRefresh] = useState(false);

  // refresh the expense list when a new expense is added
  const handleExpenseAdded = () => {
    setRefresh((prev) => !prev);
  };

  return (
    <div className="App">
      {/* ===== TOP NAVBAR ===== */}
      <header className="top-navbar">
        <h1 className="app-title">Expense Tracker</h1>
        <nav className="navbar">
          <ul>
            <li
              className={activeTab === "add" ? "active" : ""}
              onClick={() => setActiveTab("add")}
            >
              Add
            </li>
            <li
              className={activeTab === "list" ? "active" : ""}
              onClick={() => setActiveTab("list")}
            >
              List
            </li>
            <li
              className={activeTab === "filter" ? "active" : ""}
              onClick={() => setActiveTab("filter")}
            >
              Filter
            </li>
          </ul>
        </nav>
      </header>

      {/* ===== MAIN CONTENT AREA ===== */}
      <main className="content-section">
        {activeTab === "add" && <AddExpense onExpenseAdded={handleExpenseAdded} />}
        {activeTab === "list" && <ExpenseList refresh={refresh} />}
        {activeTab === "filter" && <FilterExpenses />}
      </main>
    </div>
  );
}


export default App;


