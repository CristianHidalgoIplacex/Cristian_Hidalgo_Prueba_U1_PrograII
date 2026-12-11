package com.example.cristian_hidalgo_prueba_u1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.EditText
import android.widget.TextView
import android.widget.Switch

import com.example.cristian_hidalgo_prueba_u1.modelo.ItemMenu
import com.example.cristian_hidalgo_prueba_u1.modelo.ItemMesa
import com.example.cristian_hidalgo_prueba_u1.modelo.CuentaMesa
import androidx.core.widget.doAfterTextChanged
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val ingresoCantidadPastel=findViewById<EditText>(R.id.ingresoCantidadPastel)
        val ingresoCantidadCazuela=findViewById<EditText>(R.id.ingresoCantidadCazuela)
        val subtotalPastel=findViewById<TextView>(R.id.subtotalPastel)
        val subtotalCazuela=findViewById<TextView>(R.id.subtotalCazuela)
        val totalComida=findViewById<TextView>(R.id.totalComida)
        val switchPropina=findViewById<Switch>(R.id.switchPropina)
        val totalPropina=findViewById<TextView>(R.id.totalPropina)
        val totalFinal=findViewById<TextView>(R.id.totalFinal)

        val pastel=ItemMenu("Pastel de choclo",12000)
        val cazuela=ItemMenu("Cazuela",10000)

        val pedidoPastel= ItemMesa(0,pastel)
        val pedidoCazuela=ItemMesa(0,cazuela)

        var cuentaMesa = CuentaMesa()
        cuentaMesa.agregarItem(pedidoPastel)
        cuentaMesa.agregarItem(pedidoCazuela)

        val formatoMoneda = NumberFormat.getCurrencyInstance(Locale("es", "CL"))

        fun actualizarMontos(){
                subtotalPastel.text=formatoMoneda.format(pedidoPastel.calcularSubtotal())
                subtotalCazuela.text=formatoMoneda.format(pedidoCazuela.calcularSubtotal())
                totalComida.text=formatoMoneda.format(cuentaMesa.calcularTotalSinPropina())
                totalPropina.text=formatoMoneda.format(cuentaMesa.calcularPropina())
                totalFinal.text=formatoMoneda.format(cuentaMesa.calcularTotalConPropina())

        }
        ingresoCantidadPastel.doAfterTextChanged{
            pedidoPastel.cantidad=ingresoCantidadPastel.text.toString().toIntOrNull() ?:0
            actualizarMontos()
        }
        ingresoCantidadCazuela.doAfterTextChanged {
            pedidoCazuela.cantidad=ingresoCantidadCazuela.text.toString().toIntOrNull()?:0
            actualizarMontos()
        }

        switchPropina.setOnCheckedChangeListener {
                _, isChecked ->
            cuentaMesa.aceptaPropina=isChecked
            actualizarMontos()
        }

    }
}