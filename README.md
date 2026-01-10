⚽ SoccerGo
SoccerGo is an advanced endless Android game developed in Kotlin.

The project was originally created as part of a User Interfaces Development course and features a modular UI architecture, sensor integration, and persistent data management.

The player controls a soccer player who must dodge falling cones, collect soccer balls, and survive as long as possible while traveling the maximum distance.

🎮 Game Overview
The spaceship moves between 5 fixed lanes at the bottom of the screen.

Cones fall from the top of the screen and must be avoided.

Soccer Balls can be collected for bonus points (Galaxies equivalent).

The game supports both button-based and sensor-based controls.

The game ends when all 3 lives are lost, triggering a custom Game Over dialog.

✨ Key Features
🚀 Gameplay
🛣️ Lane-Based Movement: The player moves left and right between 5 predefined lanes.

☄️ Random Falling Cones: Obstacles are generated randomly and fall at a configurable speed.

⚽ Soccer Ball Collection: Collecting balls grants bonus points to the player.

❤️ Lives System: The player starts with 3 lives. Each collision with a cone removes one heart.

🎛️ Controls
🎮 Button Controls: On-screen left (←) and right (→) buttons.

📱 Tilt (Sensor) Controls:

Implemented using a custom sensor API.

Tilt Left/Right → Move the soccer player.

Tilt Forward → Increase game speed.

Tilt Backward → Decrease game speed.

🔊 Audio & Feedback
💥 Collision Feedback: Vibration and sound effects play upon hitting a cone.

⚽ Goal Sound: Custom audio when a soccer ball is collected.

🏆 High Scores System
📊 Top 10 High Scores Table: Scores are stored persistently using SharedPreferences.

💾 Persistence: Gson is used to serialize and deserialize score objects.

🧩 Modular UI: The scores screen is implemented using Fragments for the list and map.

📍 Geo-Location: Each high score is saved with the geographic location where it was achieved.

🗺️ Map Integration
🗺️ Google Maps Integration: Score locations are displayed on an interactive map.

🎯 Clicking a score in the list automatically zooms the map to the corresponding location.

🎨 Visuals
Custom App Icon.

Responsive Soccer-themed design with consistent visuals.

## 📸 Screenshots

<p align="center">
  <img src="app/screenshots/menu.jpg" width="200" title="Main Menu">
  <img src="app/screenshots/game.jpg" width="200" title="Gameplay">
  <img src="app/screenshots/map.jpg" width="200" title="High Scores Map">
  <img src="app/screenshots/endGame.jpg" width="200" title="Game Over">
</p>