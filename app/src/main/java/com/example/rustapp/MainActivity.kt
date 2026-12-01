package com.example.rustapp

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    companion object {
        init {
            System.loadLibrary("rust")
        }
    }

    external fun nativeAdd(a: Int, b: Int): Int

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(40, 80, 40, 40)
        }

        val result = TextView(this).apply {
            text = "Resultado: aguardando"
            textSize = 24f
        }

        val button = Button(this).apply {
            text = "Executar Rust"

            setOnClickListener {
                val value = nativeAdd(2, 3)
                result.text = "Resultado: 2 + 3 = $value"
            }
        }

        layout.addView(result)
        layout.addView(button)

        setContentView(layout)
    }
}
