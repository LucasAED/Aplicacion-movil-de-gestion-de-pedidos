package com.cibertec.pedidoapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import com.cibertec.pedidoapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarCliente)

        binding.btnSiguiente.setOnClickListener {
            val nombre = binding.inputNombre.text.toString().trim()
            val direccion = binding.inputDireccion.text.toString().trim()
            val dni = binding.inputDni.text.toString().trim()

            if (nombre.isEmpty() || direccion.isEmpty() || dni.isEmpty()) {
                Snackbar.make(binding.root, "Completa todos los campos.", Snackbar.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent(this, PedidoActivity::class.java).apply {
                putExtra(Constants.EXTRA_NOMBRE, nombre)
                putExtra(Constants.EXTRA_DIRECCION, direccion)
                putExtra(Constants.EXTRA_DNI, dni)
            }
            startActivity(intent)
        }
    }
}
