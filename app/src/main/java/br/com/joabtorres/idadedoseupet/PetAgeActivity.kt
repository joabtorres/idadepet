package br.com.joabtorres.idadedoseupet

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class PetAgeActivity : AppCompatActivity() {

    private lateinit var imagem: ImageView
    private lateinit var inputText: EditText
    private lateinit var txtDescription: TextView
    private lateinit var txtInput: TextView
    private lateinit var btn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pet_age)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        imagem = findViewById(R.id.imagemPet)
        inputText = findViewById(R.id.editTextAge)
        txtDescription = findViewById(R.id.txtPet)
        txtInput = findViewById(R.id.txtInput)
        btn = findViewById(R.id.btnCalc)

        val pet = intent.getStringExtra("PET").toString()
        when (pet) {
            "dog" -> this.viewDog()
            "cat" -> this.viewCat()
            else -> this.viewRabbit()
        }

        btn.setOnClickListener {
            val age: Int? = inputText.text.toString().toIntOrNull()
            if (age != null) {
                this.resultView(pet, age)
            } else {
                10
                Toast.makeText(this, "Informe a idade do seu pet", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun resultView(pet: String, age: Int) {
        val intent = Intent(this, PetResultActivity::class.java)
        intent.putExtra("PET", pet)
        intent.putExtra("idade", age)
        startActivity(intent)
    }

    private fun viewCat() {
        imagem.setImageResource(R.drawable.gato_icon)
        txtDescription.text = getString(R.string.cat_description)
        txtInput.text = getString(R.string.input_cat)
        btn.setBackgroundResource(R.drawable.button_cat)
    }

    private fun viewRabbit() {
        imagem.setImageResource(R.drawable.coelho_icon)
        txtDescription.text = getString(R.string.rabbit_description)
        txtInput.text = getString(R.string.input_rabbit)
        btn.setBackgroundResource(R.drawable.button_rabbit)
    }

    private fun viewDog() {
        imagem.setImageResource(R.drawable.dog_icon)
        txtDescription.text = getString(R.string.dog_description)
        txtInput.text = getString(R.string.input_dog)
        btn.setBackgroundResource(R.drawable.button_dog)
    }
}