# 🌳 Mathematics Forest (Forest Saver)

**Mathematics Forest** is an advanced educational desktop game developed using **Java Swing** and **MySQL**. It blends arcade-style survival gameplay with mathematical challenges, requiring players to solve arithmetic operations to protect a digital forest from burning down.

---

## 🎮 Game Objective
 The forest is under siege! Numbered **Fireballs** and massive **Bosses** are raining from the sky.
* **Your Goal:** Catch the **Water Balls** (which contain math operations like `5 + 3`) and drag them onto the Fireball that matches the result (e.g., `8`) to extinguish it.
* **Boss Battles:** Be prepared for a giant Boss enemy that spawns every 200 points!
* **Survival:** Keep the forest's health above 0. Use your math skills and the special "Rain" ability to survive as long as possible.

---

## ✨ Key Features

### 1. 👹 Advanced Boss System
* **Spawn Logic:** A massive Boss appears when the player reaches **200 points** (and subsequently after every 500 points).
* **Health System:** The Boss has a high HP bar and requires multiple correct answers to be defeated.
* **Safe Zone Spawning:** While the Boss is active, smaller fireballs spawn only on the far left or right sides of the screen to prevent visual overlapping.
* **Victory:** Upon defeating the Boss, a special victory message **"HARİKASIN! ORMAN BÜYÜK TEHLİKEDEN KURTULDU"** (You are awesome! Forest saved from great danger) is displayed.

### 2. 🌪️ Dynamic Weather (Wind Effect)
* **Visual Feedback:** When the wind blows, the trees in the background visibly shake and tremble.
* **Fire Intensity:** If trees are burning during a windstorm, the fire animation grows larger (`+40% size`) and becomes more erratic.
* **Difficulty Spike:** Falling fireballs accelerate during the wind event.

### 3. 🏆 Combo & Score System
* **Combo Multiplier:** Answering correctly in rapid succession increases your Combo counter (`x2`, `x3`), granting bonus points.
* **Leaderboard:** High scores are saved to a **MySQL Database** and displayed in a modern tabbed panel (Level 1, 2, 3).
* **Secure Saving:** The game includes a "Score Lock" mechanism to prevent duplicate database entries when the game ends.

### 4. 🛠️ Game Mechanics
* **Anti-Overlap System:** An intelligent algorithm (with up to 100 retry attempts) ensures fireballs do not spawn on top of each other or the Boss.
* **Rain Ability:** A special **"RAIN (+20)"** button appears randomly at the top right, allowing players to heal the forest.
* **Boundary Checks:** Water balls are clamped to the screen edges, preventing them from being dragged outside the game window.

---

## 🛠️ Technology Stack

* **Language:** Java (JDK 8+)
* **GUI Framework:** Java Swing (JPanel, JFrame, Graphics2D) & AWT
* **Database:** MySQL (JDBC Connection)
* **Concepts:** OOP (Inheritance, Polymorphism, Abstraction), Collision Detection, Game Loop (Timer), Event Handling.

---

## 📂 Project Structure

| Class | Description |
| :--- | :--- |
| **`Main.java`** | The entry point of the application. Launches the `GameFrame` within the Event Dispatch Thread. |
| **`GameFrame.java`** | Manages the main window and `CardLayout` navigation (Menu -> Level Select -> Game -> Score). |
| **`MenuPanel.java`** | The main menu interface containing buttons for New Game, Levels, Leaderboard, and Exit. |
| **`LevelPanel.java`** | **Difficulty Selection Screen.** Allows the player to choose between Easy, Medium, or Hard modes. |
| **`GamePanel.java`** | **The Game Engine.** Handles the game loop, rendering graphics, physics, Boss logic, wind effects, mouse inputs, and collision detection. |
| **`Boss.java`** | Represents the Boss enemy with specific health, size, and dynamic value generation logic. |
| **`FireBall.java`** | Represents the falling enemy fireballs. Inherits from `OyunNesnesi`. |
| **`WaterBall.java`** | Represents the player's water balls (answers). Inherits from `OyunNesnesi`. |
| **`GameEntity.java`** | **Abstract Base Class.** Defines common properties (x, y, width, height) for all game objects. |
| **`DatabaseManager.java`** | Handles MySQL connections, creates tables automatically, and saves/retrieves high scores. |
| **`ScorePanel.java`** | Displays the top 5 players for each difficulty level using a `JTabbedPane`. |

---

## 🚀 Installation & Setup

### 1. Database Configuration
Before running the game, you must set up the MySQL database.
1.  Open your MySQL Workbench or Command Line.
2.  Run the following command:
    ```sql
    CREATE DATABASE matematik_oyunu;
    ```
3.  **Important:** Open the `DatabaseManager.java` file and update the credentials:
    ```java
    private static final String USER = "root"; // Your MySQL Username
    private static final String PASSWORD = "YOUR_PASSWORD"; // Your MySQL Password
    ```

### 2. Running the Game
1.  Open the project in **NetBeans**, **IntelliJ IDEA**, or **Eclipse**.
2.  Ensure the `mysql-connector-java` library (.jar) is added to your project dependencies/libraries.
3.  Run the `Main.java` file.

---

## 🎮 How to Play

1.  **Menu:** Click "YENİ OYUN" (New Game) or go to "LEVELLER" to select a specific difficulty.
2.  **Gameplay:**
    * Observe the number on the falling **Fireball** (e.g., `20`).
    * Find a **Water Ball** that contains a math operation resulting in that number (e.g., `10 + 10` or `40 / 2`).
    * **Drag and Drop** the water ball onto the target fireball using your mouse.
3.  **Abilities:**
    * Keep an eye on the top right corner. When the **"YAĞMUR (+20)"** button appears, click it to restore the forest's health.
4.  **Game Over:** If the forest health drops to 0, the game ends, and your score is automatically saved to the leaderboard.

---

## 👥 Authors

* **Ufuk Çöz**
* **Mevlüt Yiğit Uğur**

---
*Developed for Visual Programming  - 2025*
