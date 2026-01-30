package com.cibertec.pedidoapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import com.cibertec.pedidoapp.databinding.ActivityConfirmacionBinding

class ConfirmacionActivity : AppCompatActivity() {
    private lateinit var binding: ActivityConfirmacionBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityConfirmacionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarConfirmacion)

        val nombre = intent.getStringExtra(Constants.EXTRA_NOMBRE) ?: ""
        val direccion = intent.getStringExtra(Constants.EXTRA_DIRECCION) ?: ""
        val dni = intent.getStringExtra(Constants.EXTRA_DNI) ?: ""
        val producto = intent.getStringExtra(Constants.EXTRA_PRODUCTO) ?: ""
        val cantidad = intent.getIntExtra(Constants.EXTRA_CANTIDAD, 0)
        val instrucciones = intent.getStringExtra(Constants.EXTRA_INSTRUCCIONES) ?: ""

        val resumen = """
            Cliente: $nombre
            Dirección: $direccion
            DNI: $dni

            Producto: $producto
            Cantidad: $cantidad
            Instrucciones: ${if (instrucciones.isBlank()) "—" else instrucciones}
        """.trimIndent()

        binding.txtResumen.text = resumen

        binding.btnModificar.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
            startActivity(intent)
            finish()
        }

        binding.btnConfirmar.setOnClickListener {
            Snackbar.make(binding.root, "¡Pedido enviado correctamente!", Snackbar.LENGTH_LONG).show()
        }
    }
}
