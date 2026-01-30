package com.cibertec.pedidoapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import com.cibertec.pedidoapp.databinding.ActivityPedidoBinding

class PedidoActivity : AppCompatActivity() {
    private lateinit var binding: ActivityPedidoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPedidoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarPedido)

        val nombre = intent.getStringExtra(Constants.EXTRA_NOMBRE) ?: ""
        val direccion = intent.getStringExtra(Constants.EXTRA_DIRECCION) ?: ""
        val dni = intent.getStringExtra(Constants.EXTRA_DNI) ?: ""

        binding.btnContinuar.setOnClickListener {
            val producto = binding.inputProducto.text.toString().trim()
            val cantidadStr = binding.inputCantidad.text.toString().trim()
            val instrucciones = binding.inputInstrucciones.text.toString().trim()

            if (producto.isEmpty() || cantidadStr.isEmpty()) {
                Snackbar.make(binding.root, "Completa producto y cantidad.", Snackbar.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val cantidad = cantidadStr.toIntOrNull()
            if (cantidad == null || cantidad <= 0) {
                Snackbar.make(binding.root, "Ingresa una cantidad válida.", Snackbar.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent(this, ConfirmacionActivity::class.java).apply {
                putExtra(Constants.EXTRA_NOMBRE, nombre)
                putExtra(Constants.EXTRA_DIRECCION, direccion)
                putExtra(Constants.EXTRA_DNI, dni)
                putExtra(Constants.EXTRA_PRODUCTO, producto)
                putExtra(Constants.EXTRA_CANTIDAD, cantidad)
                putExtra(Constants.EXTRA_INSTRUCCIONES, instrucciones)
            }
            startActivity(intent)
        }
    }
}
