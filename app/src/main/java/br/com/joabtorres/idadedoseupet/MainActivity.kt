package br.com.joabtorres.idadedoseupet

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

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

        val btnDog = findViewById<Button>(R.id.btnDog);
        btnDog.setOnClickListener {
            val intent = Intent(this, PetAgeActivity::class.java)
            intent.putExtra("PET", "dog")
            startActivity(intent)
        }

        val btnCat = findViewById<Button>(R.id.btnCat);
        btnCat.setOnClickListener {
            val intent = Intent(this, PetAgeActivity::class.java)
            intent.putExtra("PET", "cat")
            startActivity(intent)
        }

        val btnRabbit = findViewById<Button>(R.id.btnRabbit);
        btnRabbit.setOnClickListener {
            val intent = Intent(this, PetAgeActivity::class.java)
            intent.putExtra("PET", "Rabbit")
            startActivity(intent)
        }
    }
}