package com.mdominguez.notbluetoothlist

import android.os.Bundle
import android.view.LayoutInflater
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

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

        val deviceList = listOf(
            Device("Auriculares JBL", "00:1A:7D:DA:71:13"),
            Device("Teclado Bluetooth", "00:1B:44:11:3A:B7"),
            Device("Ratón Logitech", "F4:5C:89:AA:12:09"),
            Device("Altavoz Sony", "C8:7F:54:90:BC:21")
        )

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val adapter = DeviceAdapter(deviceList) {device ->
            showDeviceDialog(device)
        }

        recyclerView.adapter = adapter
    }

    private fun showDeviceDialog(device: Device) {
        val view = LayoutInflater.from(this).inflate(R.layout.device_dialog, null)

        view.findViewById<TextView>(R.id.dialogName).text = device.name
        view.findViewById<TextView>(R.id.dialogMac).text = device.mac

        AlertDialog.Builder(this)
            .setTitle("Detalles del dispositivo")
            .setView(view)
            .setPositiveButton("Cerrar",null)
            .show()
    }
}