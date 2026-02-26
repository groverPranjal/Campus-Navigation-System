# 🎓 Campus Navigation System

A Java-based console application that helps users find the shortest path between campus locations using **Graphs** and **Dijkstra's Algorithm**.

---

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Project Structure](#project-structure)
- [Data Structures Used](#data-structures-used)
- [How to Run](#how-to-run)
- [Usage Guide](#usage-guide)
- [Sample Output](#sample-output)
- [Technologies](#technologies)

---

## 📖 Overview

The Campus Navigation System models campus buildings as **nodes** and paths between them as **weighted edges** in a graph. It uses **Dijkstra's Algorithm** to find the shortest path between any two locations, considering distance as the weight.

---

## ✨ Features

| Feature | Description |
|---------|-------------|
| **View All Buildings** | Display all campus locations with details |
| **Find Shortest Path** | Dijkstra's algorithm with step-by-step directions |
| **Find All Paths** | Show distances to all locations from a source |
| **Search Buildings** | Search by name or category |
| **View Campus Map** | Visual 2D representation with legend |
| **Add Custom Building** | Add new buildings and paths |
| **Recent Searches** | Track last 10 searches |
| **Save/Load Data** | Persist campus data to file |

---

## 📂 Project Structure

```
Campus Navigation System/
├── Building.java        # Building class with name, category, position
├── Edge.java           # Edge class with destination, weight, path type
├── Graph.java          # Graph with adjacency list, building mapping
├── Dijkstra.java       # Shortest path algorithm with directions
├── CampusMap.java      # Visual 2D map display
├── DataManager.java    # Save/Load campus data + sample campus
├── Main.java           # Menu-driven main program
└── README.md           # This file
```

---

## 🏗️ Data Structures Used

| Data Structure | Purpose |
|----------------|---------|
| **HashMap<Integer, Building>** | Store buildings by ID for O(1) lookup |
| **HashMap<String, Integer>** | Map building names to IDs |
| **ArrayList<ArrayList<Edge>>** | Adjacency list for graph representation |
| **PriorityQueue<int[]>** | Min-heap for Dijkstra's O(E log V) complexity |
| **int[] parent** | Store predecessor for path reconstruction |
| **LinkedList<String>** | Recent search history (FIFO) |

---

## 🏃 How to Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher

### Compile
```bash
cd /Users/pranjal/Desktop/DSA\ Project
javac *.java
```

### Run
```bash
java Main
```

---

## 📖 Usage Guide

### Main Menu Options

```
╔══════════════════════════════════════════════════════╗
║                    MAIN MENU                         ║
╠══════════════════════════════════════════════════════╣
║  [1] View All Buildings                             ║
║  [2] Find Shortest Path                             ║
║  [3] Find All Paths From Location                    ║
║  [4] Search Buildings                               ║
║  [5] View Campus Map                                ║
║  [6] Add Custom Building & Path                     ║
║  [7] View Recent Searches                           ║
║  [8] Save Campus Data                              ║
║  [9] Load Campus Data                              ║
║  [0] Exit                                           ║
╚══════════════════════════════════════════════════════╝
```

### Sample Campus (Pre-loaded)

| ID | Building | Category |
|----|----------|----------|
| 0 | Main Gate | Gate |
| 1 | Admin Block | Office |
| 2 | Library | Library |
| 3 | Computer Science | Academic |
| 4 | Cafeteria | Cafeteria |
| 5 | Hostel A | Hostel |
| 6 | Hostel B | Hostel |
| 7 | Sports Complex | Gym |

---

## 📊 Sample Output

### Find Shortest Path (Main Gate to Computer Science)

```
===== FIND SHORTEST PATH =====

Available buildings:
  [0] Main Gate
  [1] Admin Block
  [2] Library
  [3] Computer Science
  ...

Enter source location ID: 0
Enter destination location ID: 3

========================================
       SHORTEST PATH RESULT
========================================
From: Main Gate
To:   Computer Science

----------------------------------------
DISTANCE: 300 meters
ESTIMATED WALKING TIME: 3 minutes
----------------------------------------

📍 STEP-BY-STEP DIRECTIONS:
----------------------------
Step 1: START at Main Gate
Step 2: Walk 100m to Admin Block
Step 3: Walk 80m to Library
Step 4: Walk 120m to Computer Science
----------------------------
✅ You have reached your destination!
========================================
```

---

## 🔧 Technologies

- **Language:** Java
- **Algorithm:** Dijkstra's Shortest Path Algorithm
- **Data Structures:** Graph (Adjacency List), HashMap, PriorityQueue
- **Input:** Java Scanner (Console-based)

---

## 📝 License

This project is created for educational purposes.

---

## 👨‍💻 Author

Created as a Data Structures & Algorithms (DSA) project demonstration.

---

## 🙏 Acknowledgments

- Based on Dijkstra's Algorithm concept
- Designed for learning graph traversal and pathfinding
