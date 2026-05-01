📡 Telecom Subscriber Management System (Console-Based)
📌 Overview

This is a Java-based console application that simulates a Telecom Subscriber Management System. It allows users to manage subscribers, devices, usage, billing, and perform analytics in a simple menu-driven interface.

The system uses core Java concepts such as:

Object-Oriented Programming (OOP)
Collections Framework (HashMap, ArrayList)
Streams & Lambda Expressions
Comparable Interface for sorting
🚀 Features
👤 Subscriber Management
Add new subscribers
Assign predefined addresses
Automatically assigns the nearest tower
📱 Device Management
Add multiple devices per subscriber
Each device gets a signal strength based on distance from the nearest tower
Prevents duplicate device entries
📊 Usage & Billing
Add usage based on hours
Converts usage into MB (1 hour = 200 MB)
Automatically calculates bill
(₹30 per 1000 MB)
📈 Analytics Dashboard
Displays:
Top user (highest data usage)
Average usage across all users
Number of heavy users (> 2000 MB)
🔍 Search Functionality
Search subscribers by:
City
Heavy usage
📲 Device Information Lookup
Retrieve subscriber details using device ID:
Name
Address
Usage
Bill
🏗️ Project Structure
tele.java
│
├── Address Class       → Stores location details (city, coordinates)
├── Device Class        → Represents user devices with signal strength
├── Subscriber Class    → Stores subscriber info, usage, billing
└── Main Class (tele)   → Handles menu and system logic
⚙️ How It Works
📍 Tower Assignment
Each subscriber is assigned the nearest telecom tower
Distance is calculated using Euclidean formula
📶 Signal Strength Calculation
Signal = 5 - (distance × 0.5)
Range: 0 to 5
💰 Billing Formula
Bill = Usage (MB) × (30 / 1000)
🖥️ Menu Options
1. Add Subscriber
2. Add Device
3. Add Usage
4. Show All Subscribers
5. Analytics Dashboard
6. Search
7. Device Info
8. Exit
📦 Preloaded Data

The system includes:

Multiple cities (Mumbai, Pune, Bangalore, etc.)
Telecom towers mapped with coordinates
▶️ How to Run
🔧 Compile
javac tele.java
▶️ Execute
java tele
💡 Example Use Case
Add a subscriber
Assign a city (auto tower selection)
Add device(s)
Add usage
View bill and analytics
🧠 Concepts Used
OOP (Encapsulation, Abstraction)
Java Collections
Streams API
Comparable Interface
Data Mapping using HashMaps
🔮 Future Enhancements
GUI version (JavaFX / Web App)
Database integration (MySQL)
Real-time tower simulation
User authentication system
REST API backend

Report : https://github.com/user-attachments/files/27273922/JAVA_OEA_REPORT.1.pdf

