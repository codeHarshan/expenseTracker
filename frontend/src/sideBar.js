import React from "react";
import "./App.css";

function Sidebar({ activeTab, setActiveTab }) {
    return (
        <div className="sidebar">
            <h2>EXPENSIO</h2>
            <ul>
                <li
                    className={activeTab === "add" ? "active" : ""}
                    onClick={() => setActiveTab("add")}
                >
                    ➕ Add
                </li>
                <li
                    className={activeTab === "list" ? "active" : ""}
                    onClick={() => setActiveTab("list")}
                >
                    📋 List
                </li>
                <li
                    className={activeTab === "filter" ? "active" : ""}
                    onClick={() => setActiveTab("filter")}
                >
                    🔍 Filter
                </li>
            </ul>
            <div className="sidebar-footer">Expense Tracker © 2025</div>
        </div>
    );
}

export default Sidebar;
