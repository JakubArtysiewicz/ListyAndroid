package com.example.listy

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val lista = mutableListOf<String>(
            "Zakupy", "Do zrobienia", "Weekend"
        )

        val dodajButton = findViewById<Button>(R.id.button)
        val poleTekstowe = findViewById<TextInputEditText>(R.id.dodaj)
        val linearLayout: LinearLayout = findViewById(R.id.wynik)

        fun dodajNotatke(notatka: String) {
            val tv = TextView(this).apply {
                text = notatka
                textSize = 16f
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    bottomMargin = 8
                }
            }

            linearLayout.addView(tv)
        }

        for (notatka in lista) {
            dodajNotatke(notatka)
        }

        dodajButton.setOnClickListener {
            val tekst = poleTekstowe.text.toString()

            if (tekst.isNotBlank()) {
                lista.add(tekst)
                dodajNotatke(tekst)
                poleTekstowe.text?.clear()
            }
        }
    }
}
