package com.example.hw_3.activities

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.hw_3.fragments.MapFragment
import com.example.hw_3.R
import com.example.hw_3.fragments.ScoreListFragment

class ScoreActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_score)

        val btnBack = findViewById<Button>(R.id.score_BTN_back)
        btnBack.setOnClickListener {
            finish()
        }

        val scoreListFragment = supportFragmentManager.findFragmentById(R.id.score_list_container) as? ScoreListFragment
        scoreListFragment?.onItemClick = { item ->
            zoomToLocation(item.latitude, item.longitude)
        }

        Handler(Looper.getMainLooper()).postDelayed({
            if (!isFinishing) {
                val mapFragment = MapFragment()
                supportFragmentManager.beginTransaction()
                    .replace(R.id.map_container, mapFragment, "MAP_TAG")
                    .commitAllowingStateLoss()
            }
        }, 600)
    }

    fun zoomToLocation(lat: Double, lng: Double) {
        val mapFragment = supportFragmentManager.findFragmentByTag("MAP_TAG") as? MapFragment

        if (mapFragment != null) {
            mapFragment.zoomToLocation(lat, lng)
        } else {
            Toast.makeText(this, "The map is still loading...", Toast.LENGTH_SHORT).show()
        }
    }
}