package com.example.hw_3

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.widget.Toast
import com.example.hw_3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var gameManager: GameManager
    private lateinit var cells: Array<Array<ImageView>>
    private lateinit var handler: Handler
    private lateinit var gameRunnable: Runnable
    private var gameRunning = false

    // שורה כן / שורה לא
    private var spawnStonesThisStep = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        gameManager = GameManager()

        cells = arrayOf(
            arrayOf(binding.img1, binding.img2, binding.img3),
            arrayOf(binding.img4, binding.img5, binding.img6),
            arrayOf(binding.img7, binding.img8, binding.img9),
            arrayOf(binding.img10, binding.img11, binding.img12),
            arrayOf(binding.img13, binding.img14, binding.img15),
            arrayOf(binding.img16, binding.img17, binding.img18)
        )

        gameManager.clearBoard()
        gameManager.randomizeTopRow()   // שורה ראשונה
        drawStones()
        updateCar()
        updateHearts()

        binding.btnleft.setOnClickListener {
            if (!gameManager.isGameOver()) {
                gameManager.moveCarLeft()
                updateCar()
            }
        }
        binding.btnright.setOnClickListener {
            if (!gameManager.isGameOver()) {
                gameManager.moveCarRight()
                updateCar()
            }
        }

        handler = Handler(Looper.getMainLooper())
        gameRunnable = object : Runnable {
            override fun run() {
                gameStep()
                if (!gameManager.isGameOver()) {
                    handler.postDelayed(this, 1000) // כל שנייה צעד
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        if (!gameRunning && !gameManager.isGameOver()) {
            handler.postDelayed(gameRunnable, 1000)
            gameRunning = true
        }
    }

    override fun onPause() {
        super.onPause()
        stopGame()
    }

    private fun vibrateOnCrash() {
        val vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val vm = getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
            vm.defaultVibrator
        } else {
            getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(
                VibrationEffect.createOneShot(
                    150,
                    VibrationEffect.DEFAULT_AMPLITUDE
                )
            )
        } else {
            vibrator.vibrate(150)
        }
    }

    private fun updateHearts() {
        val lives = gameManager.getLives()
        binding.heart3.visibility = if (lives >= 1) View.VISIBLE else View.INVISIBLE
        binding.heart2.visibility = if (lives >= 2) View.VISIBLE else View.INVISIBLE
        binding.heart1.visibility = if (lives >= 3) View.VISIBLE else View.INVISIBLE
    }

    private fun updateCar() {
        val col = gameManager.getCarCol()
        binding.car1.visibility = if (col == 0) View.VISIBLE else View.INVISIBLE
        binding.car2.visibility = if (col == 1) View.VISIBLE else View.INVISIBLE
        binding.car3.visibility = if (col == 2) View.VISIBLE else View.INVISIBLE
    }

    private fun drawStones() {
        for (r in 0 until GameManager.ROWS) {
            for (c in 0 until GameManager.COLS) {
                val cellValue = gameManager.getCell(r, c)
                if (cellValue == 1) {
                    cells[r][c].setImageResource(R.drawable.rock)
                } else {
                    cells[r][c].setImageResource(0)
                }
            }
        }
    }

    private fun gameStep() {
        if (gameManager.isGameOver()) {
            stopGame()
            return
        }
        val crashed = gameManager.checkCollisionAndHandle()
        if (crashed) {
            vibrateOnCrash()
            Toast.makeText(this, "Crash!", Toast.LENGTH_SHORT).show()
            updateHearts()

            if (gameManager.isGameOver()) {
                Toast.makeText(this, "Game Over!", Toast.LENGTH_LONG).show()
                stopGame()
            }
        }
        gameManager.moveStonesDown()

        if (spawnStonesThisStep) {
            gameManager.randomizeTopRow()
        } else {
            gameManager.clearRow(0)
        }
        spawnStonesThisStep = !spawnStonesThisStep

        drawStones()

    }

    private fun stopGame() {
        if (::handler.isInitialized) {
            handler.removeCallbacks(gameRunnable)
        }
        gameRunning = false
        binding.btnleft.isEnabled = false
        binding.btnright.isEnabled = false
    }
}
