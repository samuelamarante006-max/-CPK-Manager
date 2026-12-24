package com.samuelamarante006.cpkmanager

import android.net.Uri
import android.os.Bundle
import android.provider.OpenableColumns
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts

class MainActivity : ComponentActivity() {

    private lateinit var statusText: TextView

    private val filePicker = registerForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->

        if (uri != null) {
            val fileName = getFileName(uri)
            statusText.text = "CPK selecionado:\n$fileName"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 32, 24, 24)
        }

        val title = TextView(this).apply {
            text = "CPK Manager"
            textSize = 26f
        }

        val description = TextView(this).apply {
            text = "Abra um arquivo CPK para começar."
            textSize = 16f
        }

        val openButton = Button(this).apply {
            text = "ABRIR CPK"
            setOnClickListener {
                filePicker.launch(arrayOf("*/*"))
            }
        }

        statusText = TextView(this).apply {
            text = "Nenhum arquivo selecionado."
            textSize = 15f
        }

        layout.addView(title)
        layout.addView(description)
        layout.addView(openButton)
        layout.addView(statusText)

        setContentView(layout)
    }

    private fun getFileName(uri: Uri): String {
        var name = "Arquivo CPK"

        contentResolver.query(uri, null, null, null, null)?.use { cursor ->
            if (cursor.moveToFirst()) {
                val index = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                if (index >= 0) {
                    name = cursor.getString(index)
                }
            }
        }

        return name
    }

    external fun stringFromJNI(): String

    companion object {
        init {
            System.loadLibrary("cpkmanager")
        }
    }
}
