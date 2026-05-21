package com.example.manejodesensores

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanOptions

class FormularioActivity : AppCompatActivity() {

    private lateinit var etId: EditText
    private lateinit var etTitulo: EditText
    private lateinit var etAutor: EditText
    private lateinit var etAnio: EditText
    private lateinit var btnEscanear: Button
    private lateinit var btnGuardar: Button
    private lateinit var btnImprimir: Button

    private val listaLibros = mutableListOf<Libro>()

    // 1. Launcher actualizado para usar la librería ZXing
    private val barcodeLauncher = registerForActivityResult(
        ScanContract()
    ) { result ->
        if (result.contents != null) {
            // Ponemos el contenido del código de barras en el EditText de ID
            etId.setText(result.contents)
            Toast.makeText(this, "Escaneado: ${result.contents}", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "Escaneo cancelado", Toast.LENGTH_SHORT).show()
        }
    }

    private val permisoCamaraLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { concedido ->
        if (concedido) lanzarEscaner()
        else Toast.makeText(this, "Se requiere permiso de cámara", Toast.LENGTH_SHORT).show()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_formulario)

        // Inicialización de vistas (Asegúrate que los IDs coincidan con tu XML)
        etId        = findViewById(R.id.etCodigo)
        etTitulo    = findViewById(R.id.etTitulo)
        etAutor     = findViewById(R.id.etAutor)
        etAnio      = findViewById(R.id.etAnio)
        btnEscanear = findViewById(R.id.btnEscanear)
        btnGuardar  = findViewById(R.id.btnGuardar)
        btnImprimir = findViewById(R.id.btnImprimir)

        btnEscanear.setOnClickListener { verificarPermisoCamara() }

        btnGuardar.setOnClickListener { guardarLibro() }

        btnImprimir.setOnClickListener { mostrarLibros() }
    }

    private fun verificarPermisoCamara() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
            == PackageManager.PERMISSION_GRANTED) {
            lanzarEscaner()
        } else {
            permisoCamaraLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    // 2. Configuración del Escáner
    private fun lanzarEscaner() {
        val options = ScanOptions().apply {
            setDesiredBarcodeFormats(ScanOptions.ALL_CODE_TYPES) // Lee QR y Barras
            setPrompt("Escanea el código de barras del libro")
            setCameraId(0) // Cámara trasera
            setBeepEnabled(true)
            setBarcodeImageEnabled(true)
            setOrientationLocked(false) // Permite girar la pantalla
        }
        barcodeLauncher.launch(options)
    }

    private fun guardarLibro() {
        val id     = etId.text.toString().trim()
        val titulo = etTitulo.text.toString().trim()
        val autor  = etAutor.text.toString().trim()
        val anio   = etAnio.text.toString().trim().toIntOrNull()

        if (id.isEmpty() || titulo.isEmpty() || autor.isEmpty() || anio == null) {
            Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
            return
        }

        listaLibros.add(Libro(id, titulo, autor, anio))
        Toast.makeText(this, "Guardado exitosamente", Toast.LENGTH_SHORT).show()
        limpiarCampos()
    }

    private fun mostrarLibros() {
        if (listaLibros.isEmpty()) {
            Toast.makeText(this, "Lista vacía", Toast.LENGTH_SHORT).show()
            return
        }
        val info = listaLibros.joinToString("\n---\n") {
            "${it.titulo} (${it.codigo}) (${it.autor}) (${it.anio})"
        }
        Toast.makeText(this, info, Toast.LENGTH_LONG).show()
    }

    private fun limpiarCampos() {
        etId.text.clear()
        etTitulo.text.clear()
        etAutor.text.clear()
        etAnio.text.clear()
    }
}