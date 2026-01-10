package com.example.hw_3.activities

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.hw_3.utilities.AccSensorApi
import com.example.hw_3.utilities.AccSensorCallBack
import com.example.hw_3.logic.GameManager
import com.example.hw_3.R
import com.example.hw_3.data.ScoreItem
import com.example.hw_3.utilities.SignalManager
import com.example.hw_3.utilities.SoundManager
import com.example.hw_3.databinding.ActivityGameBinding
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
class GameActivity : AppCompatActivity() {
    companion object {
        const val GAME_TYPE_KEY = "GAME_TYPE_KEY"
        const val GAME_TYPE_SENSORS = 1
        const val GAME_TYPE_BUTTONS = 0

        const val IS_FAST_KEY = "IS_FAST_MODE"
    }
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private lateinit var binding: ActivityGameBinding
    private lateinit var gameManager: GameManager
    private lateinit var accSensorApi: AccSensorApi
    private lateinit var soundManager: SoundManager
    private lateinit var signalManager: SignalManager
    private var gameType: Int = GAME_TYPE_BUTTONS
    private lateinit var cells: Array<Array<ImageView>>
    private lateinit var handler: Handler
    private lateinit var gameRunnable: Runnable
    private var gameRunning = false
    private var gameSpeedMs: Long = 500L
    val minSpeed: Long = 150L
    val maxSpeed: Long = 1000L
    private var coinScore = 0
    private var distanceKm = 0.0
    private val tiltThreshold = 3.5f
    private var spawnObstaclesThisStep = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityGameBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.game)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        gameManager = GameManager()
        soundManager = SoundManager(this)
        signalManager = SignalManager(this)
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)

        accSensorApi = AccSensorApi(this, object : AccSensorCallBack {
            override fun data(x: Float, y: Float, z: Float) {
                runOnUiThread {
                    handleTilt(x, y)
                }
            }
        })

        val bundle = intent.getBundleExtra("BUNDLE")
        gameType = bundle?.getInt(GAME_TYPE_KEY, GAME_TYPE_BUTTONS) ?: GAME_TYPE_BUTTONS
        val isFast = bundle?.getBoolean("IS_FAST_MODE", false) ?: false

        if (isFast) {
            gameSpeedMs = 500L
        }
        if (gameType == GAME_TYPE_SENSORS) {
            binding.btnLeft.visibility = View.GONE
            binding.btnRight.visibility = View.GONE
        } else {
            binding.btnLeft.visibility = View.VISIBLE
            binding.btnRight.visibility = View.VISIBLE

            binding.btnLeft.setOnClickListener {
                gameManager.movePlayerLeft()
                updatePlayer()
            }
            binding.btnRight.setOnClickListener {
                gameManager.movePlayerRight()
                updatePlayer()
            }
        }

        cells = arrayOf(
            arrayOf(binding.img1,  binding.img2,  binding.img3,  binding.img4,  binding.img5),
            arrayOf(binding.img6,  binding.img7,  binding.img8,  binding.img9,  binding.img10),
            arrayOf(binding.img11, binding.img12, binding.img13, binding.img14, binding.img15),
            arrayOf(binding.img16, binding.img17, binding.img18, binding.img19, binding.img20),
            arrayOf(binding.img21, binding.img22, binding.img23, binding.img24, binding.img25),
            arrayOf(binding.img26, binding.img27, binding.img28, binding.img29, binding.img30)
        )

        gameManager.clearBoard()
        gameManager.randomizeTopRow()
        drawObstacles()
        updatePlayer()
        updateHearts()

        handler = Handler(Looper.getMainLooper())
        gameRunnable = object : Runnable {
            override fun run() {
                gameStep()
                if (!gameManager.isGameOver() && gameRunning) {
                    handler.postDelayed(this, gameSpeedMs)
                }
            }
        }
    }
    private fun handleTilt(x: Float, y: Float) {
        if (gameType != GAME_TYPE_SENSORS || gameManager.isGameOver())
            return
        val targetCol = when {
            x < -tiltThreshold -> 4
            x < -(tiltThreshold / 2) -> 3
            x > tiltThreshold -> 0
            x > (tiltThreshold / 2) -> 1
            else -> 2
        }

        if (gameManager.getPlayerCol() != targetCol) {
            gameManager.setPlayerCol(targetCol)
            updatePlayer()
        }
        val oldSpeed = gameSpeedMs
        if (y < -3.0f) {
            gameSpeedMs = (gameSpeedMs - 30).coerceAtLeast(minSpeed)
        } else if (y > 3.0f) {
            gameSpeedMs = (gameSpeedMs + 30).coerceAtMost(maxSpeed)
        }
    }
    private fun updateHearts() {
        val lives = gameManager.getLives()
        binding.heart3.visibility = if (lives >= 1) View.VISIBLE else View.INVISIBLE
        binding.heart2.visibility = if (lives >= 2) View.VISIBLE else View.INVISIBLE
        binding.heart1.visibility = if (lives >= 3) View.VISIBLE else View.INVISIBLE
    }
    private fun updatePlayer() {
        val col = gameManager.getPlayerCol()
        binding.player1.visibility = if (col == 0) View.VISIBLE else View.INVISIBLE
        binding.player2.visibility = if (col == 1) View.VISIBLE else View.INVISIBLE
        binding.player3.visibility = if (col == 2) View.VISIBLE else View.INVISIBLE
        binding.player4.visibility = if (col == 3) View.VISIBLE else View.INVISIBLE
        binding.player5.visibility = if (col == 4) View.VISIBLE else View.INVISIBLE
    }
    private fun drawObstacles() {
        for (r in 0 until GameManager.ROWS) {
            for (c in 0 until GameManager.COLS) {
                val cellValue = gameManager.getCell(r, c)
                when (cellValue) {
                    1 -> cells[r][c].setImageResource(R.drawable.cones)
                    2 -> cells[r][c].setImageResource(R.drawable.soccerball)
                    else -> cells[r][c].setImageResource(0)
                }
            }
        }
    }
    private fun showGameOverDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Game Over")
        builder.setMessage("Enter your name:")
        val input = EditText(this)
        input.hint = "Your Name"
        builder.setView(input)
        builder.setCancelable(false)
        builder.setMessage("What would you like to do??")
        builder.setCancelable(false)

        builder.setPositiveButton("Try again") { _, _ ->
            val name = input.text.toString().ifEmpty { "Guest" }
            saveScore(name)
            restartGame()
        }

        builder.setNegativeButton("Back to menu") { _, _ ->
            val name = input.text.toString().ifEmpty { "Guest" }
            saveScore(name)
            finish()
        }

        val dialog = builder.create()
        dialog.show()
    }
    private fun restartGame() {
        gameManager.clearBoard()
        gameManager.resetLives()
        coinScore = 0
        distanceKm = 0.0
        binding.LBLDistance.text = "0.0 km"
        binding.LBLCoins.text = "⚽ 0"

        updateHearts()
        updatePlayer()
        drawObstacles()

        gameRunning = true
        handler.postDelayed(gameRunnable, gameSpeedMs)
    }
    private fun handleGameOver() {
        stopGame()
        showGameOverDialog()
    }
    private fun gameStep() {
        if (gameManager.isGameOver()) {
            handleGameOver()
            return
        }

        val collisionType = gameManager.checkCollisionAndHandle()

        if (collisionType == 1) {
            signalManager.vibrate()
            soundManager.playCrashSound()
            updateHearts()

            if (gameManager.isGameOver()) {
                handleGameOver()
                return
            }

            Toast.makeText(this, "Oops! Crash!", Toast.LENGTH_SHORT).show()
        } else if (collisionType == 2) {
            coinScore++
            Toast.makeText(this, "Ball Collected! +1 Point", Toast.LENGTH_SHORT).show()
        }
        gameManager.moveObstaclesDown()
        distanceKm += 0.1
        binding.LBLDistance.text = String.format("%.1f km", distanceKm)
        binding.LBLCoins.text = "⚽ $coinScore"

        if (spawnObstaclesThisStep) {
            gameManager.randomizeTopRow()
        } else {
            gameManager.clearRow(0)
        }
        spawnObstaclesThisStep = !spawnObstaclesThisStep
        drawObstacles()
    }
    private fun saveScore(playerName: String) {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
            == PackageManager.PERMISSION_GRANTED) {

            fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                val lat = location?.latitude ?: 0.0
                val lng = location?.longitude ?: 0.0
                actualSaveProcess(playerName,lat, lng)
            }
        } else {
            actualSaveProcess(playerName,0.0, 0.0)
        }
    }
    private fun actualSaveProcess(playerName: String, lat: Double, lng: Double) {
        val sharedPref = getSharedPreferences("MyGamePrefs", MODE_PRIVATE)
        val gson = Gson()

        val json = sharedPref.getString("SCORE_LIST", null)
        val type = object : TypeToken<MutableList<ScoreItem>>() {}.type
        val scoreList: MutableList<ScoreItem> = if (json == null) mutableListOf() else gson.fromJson(json, type)

        val newRecord = ScoreItem(
            playerName = playerName,
            km = distanceKm,
            ballPoints = coinScore,
            latitude = lat,
            longitude = lng
        )
        scoreList.add(newRecord)

        val topTen = scoreList.sortedByDescending { it.km }.take(10)
        sharedPref.edit().putString("SCORE_LIST", gson.toJson(topTen)).apply()
    }
    private fun stopGame() {
        if (::handler.isInitialized) {
            handler.removeCallbacks(gameRunnable)
        }
        gameRunning = false
    }

    override fun onResume() {
        super.onResume()
        if (gameType == GAME_TYPE_SENSORS) {
            accSensorApi.start()
        }
        if (!gameRunning && !gameManager.isGameOver()) {
            handler.postDelayed(gameRunnable, gameSpeedMs)
            gameRunning = true
        }
    }
    override fun onPause() {
        super.onPause()
        accSensorApi.stop()
        stopGame()
    }
    override fun onDestroy() {
        super.onDestroy()
        stopGame()
        soundManager.release()
    }
}