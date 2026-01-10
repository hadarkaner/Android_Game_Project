# ⚽ SoccerGo

SoccerGo is an advanced endless Android game developed in Kotlin.

The project was originally created as part of a User Interfaces Development course and features a modular UI architecture, sensor integration, and persistent data management.

The player controls a soccer player who must dodge falling cones, collect soccer balls, and survive as long as possible while traveling the maximum distance.

<br>
<p align="left">
  <img src="app/screenshots/menu.jpg" width="200">
</p>

<br>

## 🎮 Game Overview
The player moves between 5 fixed lanes at the bottom of the screen.

Cones fall from the top of the screen and must be avoided.

Soccer Balls can be collected for bonus points.

The game supports both button-based and sensor-based controls.

The game ends when all 3 lives are lost, triggering a custom Game Over dialog.

<br>
<p align="left">
  <img src="app/screenshots/menu.jpg" width="200">
</p>

<br>

## ✨ Unique Features
#### ⚽ Match Logic
🏃 **Lane-Based Movement**: The player moves left and right between 5 predefined lanes.

🚧 **Random Falling Cones**: Obstacles are generated randomly and fall at a configurable speed.

⚽ **Soccer Ball Collection**: Collecting balls grants bonus points to the player.

❤️ **Lives System**: The player starts with 3 lives. Each collision with a cone removes one heart.

<br>
<p align="left">
  <img src="app/screenshots/menu.jpg" width="200">
</p>

<br>

## 🎛️ Navigation Methods
🎮 Button Controls: On-screen left (←) and right (→) buttons.

📱 Tilt (Sensor) Controls:

Implemented using a custom sensor API.

Tilt Left/Right → Move the soccer player.

Tilt Forward → Increase game speed.

Tilt Backward → Decrease game speed.

<br>
<p align="left">
  <img src="app/screenshots/menu.jpg" width="200">
</p>

<br>

## 🔊 Audio
📢 Collision Feedback: Vibration and sound effects play upon hitting a cone.

<br>
<p align="left">
  <img src="app/screenshots/menu.jpg" width="200">
</p>

<br>

## 🏆 High Scores System
* 📊 Top 10 High Scores Table:
  Local ranking system preserving the highest game scores.

* 💾 Persistence:
  Secure serialization of session data into persistent JSON strings.

* 🧩 Modular UI: 
The scores screen is implemented using Fragments for the list and map.

* 📍 Geo-Location:
  Automatic GPS logging for every record to map exactly where the match was played.

<br>
<p align="left">
  <img src="app/screenshots/menu.jpg" width="200">
</p>

<br>

## 🗺️ Map Integration

* 🗺️ Google Maps Integration: 
Score locations are displayed on an interactive map.

* 🎯 Clicking a score in the list automatically zooms the map to the corresponding location.

<br>
<p align="left">
  <img src="app/screenshots/menu.jpg" width="200">
</p>

<br>

## 🎨 Visuals
Custom App Icon.

Responsive Soccer-themed design with consistent visuals.

## 📸 Visuals

### 🏠 Main Menu
<p align="center">
<img src="app/screenshots/menu.jpg" width="250" title="Main Menu">
</p>

### 🎮 Gameplay
<p align="center">
<img src="app/screenshots/game.jpg" width="250" title="Gameplay">
</p>

### 🏁 Game Over Dialog
<p align="center">
<img src="app/screenshots/endGame.jpg" width="250" title="Game Over">
</p>

### 🏆 High Scores & Map
<p align="center">
<img src="app/screenshots/map.jpg" width="250" title="High Scores Map">
</p>

