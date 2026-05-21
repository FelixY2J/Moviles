package com.example.mapas

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import com.google.android.gms.maps.*
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.model.*

class MainActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var mMap: GoogleMap
    private var puntoSeleccionado: LatLng? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)

        val btnAbrir = findViewById<Button>(R.id.btnAbrirMaps)

        findViewById<Button>(R.id.btnNormal).setOnClickListener {
            mMap.mapType = GoogleMap.MAP_TYPE_NORMAL
        }

        findViewById<Button>(R.id.btnSatelite).setOnClickListener {
            mMap.mapType = GoogleMap.MAP_TYPE_SATELLITE
        }

        findViewById<Button>(R.id.btnHibrido).setOnClickListener {
            mMap.mapType = GoogleMap.MAP_TYPE_HYBRID
        }

        findViewById<Button>(R.id.btnRuta).setOnClickListener {
            dibujarRuta()
        }

        btnAbrir.setOnClickListener {
            puntoSeleccionado?.let {
                val uri = Uri.parse("geo:${it.latitude},${it.longitude}?q=${it.latitude},${it.longitude}")
                val intent = Intent(Intent.ACTION_VIEW, uri)
                startActivity(intent)
            }
        }
    }

    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap

        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            mMap.isMyLocationEnabled = true
        } else {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                1
            )
        }

        val btnAbrir = findViewById<Button>(R.id.btnAbrirMaps)

        mMap.setOnMapClickListener { latLng ->

            mMap.clear()
            puntoSeleccionado = latLng

            mMap.addMarker(
                MarkerOptions()
                    .position(latLng)
            )

            btnAbrir.visibility = View.VISIBLE
        }

        val inicio = LatLng(20.6597, -103.3496)
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(inicio, 12f))
    }

    private fun dibujarRuta() {
        val puntoA = LatLng(20.713229, -103.311022)
        val puntoB = LatLng(20.703157, -103.389242)

        mMap.clear()

        mMap.addMarker(MarkerOptions().position(puntoA).title("Inicio"))
        mMap.addMarker(MarkerOptions().position(puntoB).title("Destino"))

        mMap.addPolyline(
            PolylineOptions()
                .add(puntoA, puntoB)
                .width(8f)
        )

        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(puntoA, 12f))
    }
}