package com.example.hw_3.activities

import android.Manifest
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.hw_3.R
import com.example.hw_3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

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

        binding.btnSensor.setOnClickListener {
            startGame(GameActivity.GAME_TYPE_SENSORS, isFast = false)
        }

        binding.btnSlowGame.setOnClickListener {
            startGame(GameActivity.GAME_TYPE_BUTTONS, isFast = false)
        }

        binding.btnFastGame.setOnClickListener {
            startGame(GameActivity.GAME_TYPE_BUTTONS, isFast = true)
        }

        binding.btnHighScores.setOnClickListener {
            val intent = Intent(this, ScoreActivity::class.java)
            startActivity(intent)
        }

        val locationPermissionRequest = registerForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions()
        ) { permissions ->
            when {
                permissions.getOrDefault(Manifest.permission.ACCESS_FINE_LOCATION, false) -> {
                }
                permissions.getOrDefault(Manifest.permission.ACCESS_COARSE_LOCATION, false) -> {
                }
                else -> {
                }
            }
        }

        locationPermissionRequest.launch(arrayOf(
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION))
    }
    private fun startGame(gameType: Int, isFast: Boolean = false) {
        val intent = Intent(this, GameActivity::class.java)
        val bundle = Bundle()
        bundle.putInt(GameActivity.GAME_TYPE_KEY, gameType)
        bundle.putBoolean(GameActivity.IS_FAST_KEY, isFast)
        intent.putExtra("BUNDLE", bundle)
        startActivity(intent)
    }
}