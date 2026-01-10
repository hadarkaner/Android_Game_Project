package com.example.hw_3.fragments

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.hw_3.R
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

class MapFragment : Fragment(), OnMapReadyCallback {
    private var googleMap: GoogleMap? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_map_container, container, false)

        val mapFragment = childFragmentManager.findFragmentById(R.id.map_inner) as SupportMapFragment?
        Handler(Looper.getMainLooper()).postDelayed({
            if (isAdded) {
                mapFragment?.getMapAsync(this)
            }
        }, 500)
        return view
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map

        val defaultLoc = LatLng(32.085300, 34.781768)
        googleMap?.moveCamera(CameraUpdateFactory.newLatLngZoom(defaultLoc, 10f))
    }

    fun zoomToLocation(lat: Double, lng: Double) {
        if (googleMap == null)
            return
        val location = LatLng(lat, lng)
        googleMap?.clear()
        googleMap?.addMarker(MarkerOptions().position(location).title("Crash Location"))
        googleMap?.animateCamera(CameraUpdateFactory.newLatLngZoom(location, 15f))
    }
}