package com.example.manejodesensores

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.os.Bundle
import android.provider.MediaStore
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class PerfilActivity : AppCompatActivity() {

    private lateinit var etNombre: EditText
    private lateinit var etApellido: EditText
    private lateinit var imgFoto: ImageView
    private lateinit var btnTomarFoto: Button
    private lateinit var btnGuardar: Button
    private lateinit var btnMostrar: Button

    private var nombreGuardado   = ""
    private var apellidoGuardado = ""
    private var fotoGuardada: Bitmap? = null

    // Permiso de cámara
    private val permisoCamaraLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { concedido ->
        if (concedido) lanzarCamara()
        else Toast.makeText(this, "Permiso de cámara denegado", Toast.LENGTH_SHORT).show()
    }

    // Cámara
    private val camaraLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val foto = result.data?.extras?.get("data") as? Bitmap
            foto?.let {
                fotoGuardada = it
                imgFoto.setImageBitmap(it)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_perfil)

        etNombre     = findViewById(R.id.etNombre)
        etApellido   = findViewById(R.id.etApellido)
        imgFoto      = findViewById(R.id.imgFoto)
        btnTomarFoto = findViewById(R.id.btnTomarFoto)
        btnGuardar   = findViewById(R.id.btnGuardar)
        btnMostrar   = findViewById(R.id.btnMostrar)

        btnTomarFoto.setOnClickListener {
            verificarPermisoCamara()
        }

        btnGuardar.setOnClickListener {
            nombreGuardado   = etNombre.text.toString().trim()
            apellidoGuardado = etApellido.text.toString().trim()

            if (nombreGuardado.isEmpty() || apellidoGuardado.isEmpty()) {
                Toast.makeText(this, "Completa nombre y apellido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            Toast.makeText(this, "Perfil guardado correctamente", Toast.LENGTH_SHORT).show()
        }

        btnMostrar.setOnClickListener {
            if (nombreGuardado.isEmpty()) {
                Toast.makeText(this, "No hay perfil guardado", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            Toast.makeText(
                this,
                "Nombre: $nombreGuardado\nApellido: $apellidoGuardado",
                Toast.LENGTH_LONG
            ).show()
            fotoGuardada?.let { imgFoto.setImageBitmap(it) }
        }
    }

    private fun verificarPermisoCamara() {
        when {
            ContextCompat.checkSelfPermission(
                this, Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED -> lanzarCamara()

            else -> permisoCamaraLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    private fun lanzarCamara() {
        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        camaraLauncher.launch(intent)
    }
}