package com.example.localizador

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import com.google.android.gms.maps.*
import com.google.android.gms.maps.model.*

class MainActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var mMap: GoogleMap

    private val puntosSeleccionados = mutableListOf<LatLng>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)

        findViewById<Button>(R.id.btnNormal).setOnClickListener {
            mMap.mapType = GoogleMap.MAP_TYPE_NORMAL
        }

        findViewById<Button>(R.id.btnSatelite).setOnClickListener {
            mMap.mapType = GoogleMap.MAP_TYPE_SATELLITE
        }

        findViewById<Button>(R.id.btnHibrido).setOnClickListener {
            mMap.mapType = GoogleMap.MAP_TYPE_HYBRID
        }

        findViewById<Button>(R.id.btnRutaMaps).setOnClickListener {
            abrirRutaEnGoogleMaps()
        }

        findViewById<Button>(R.id.btnRutaApp).setOnClickListener {
            dibujarRutaEnApp()
        }

        findViewById<Button>(R.id.btnLimpiar).setOnClickListener {
            limpiarPuntos()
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

        val inicio = LatLng(20.6597, -103.3496)
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(inicio, 12f))

        mMap.setOnMapClickListener { latLng ->

            puntosSeleccionados.add(latLng)

            mMap.addMarker(
                MarkerOptions()
                    .position(latLng)
                    .title("Punto ${puntosSeleccionados.size}")
            )
        }
    }

    private fun abrirRutaEnGoogleMaps() {
        if (puntosSeleccionados.size < 2) return //solo al elegir mas de 2 puntos

        val origen = puntosSeleccionados.first()
        val destino = puntosSeleccionados.last()

        val uri = Uri.parse(
            "https://www.google.com/maps/dir/" +
                    "${origen.latitude},${origen.longitude}/" +
                    "${destino.latitude},${destino.longitude}"
        )

        val intent = Intent(Intent.ACTION_VIEW, uri)
        startActivity(intent)
    }

    private fun dibujarRutaEnApp() { //uso de polilinea anterior
        if (puntosSeleccionados.size < 2) return

        mMap.addPolyline(
            PolylineOptions()
                .addAll(puntosSeleccionados)
                .width(8f)
        )
    }

    private fun limpiarPuntos() {
        mMap.clear()
        puntosSeleccionados.clear()

        val inicio = LatLng(20.6597, -103.3496) //guadalajara
        mMap.moveCamera(
            CameraUpdateFactory.newLatLngZoom(inicio, 12f)
        )
    }
}