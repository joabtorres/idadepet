package br.com.joabtorres.idadedoseupet

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.com.joabtorres.idadedoseupet.model.Cat
import br.com.joabtorres.idadedoseupet.model.Dog
import br.com.joabtorres.idadedoseupet.model.Rabbit

class PetResultActivity : AppCompatActivity() {
    private lateinit var imageView: ImageView
    private lateinit var txtView: TextView
    private lateinit var txtView2: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pet_result)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        imageView = findViewById(R.id.imageView3)
        txtView = findViewById(R.id.ageResult)
        txtView2 = findViewById(R.id.txtResultDescripiton)

        val pet = intent.getStringExtra("PET").toString()
        val age = intent.getIntExtra("idade", 0)

        when (pet) {
            "dog" -> viewDog(age)
            "cat" -> viewCat(age)
            else -> viewRabbit(age)
        }
    }

    private fun viewDog(age: Int) {
        imageView.setImageResource(R.drawable.dog_icon)
        val animal = Dog(age)
        txtView.text = "${animal.calculateHumanAge()} ANOS"
        txtView2.text = getString(dogMessage(animal.calculateHumanAge()))
    }


    private fun viewCat(age: Int) {
        imageView.setImageResource(R.drawable.gato_icon)
        val animal = Cat(age)
        txtView.text = "${animal.calculateHumanAge()} ANOS"
        txtView2.text = getString(catMessage(animal.calculateHumanAge()))
    }

    private fun viewRabbit(age: Int) {
        imageView.setImageResource(R.drawable.coelho_icon)
        val animal = Rabbit(age)
        txtView.text = "${animal.calculateHumanAge()} ANOS"
        txtView2.text = getString(rabbitMessage(animal.calculateHumanAge()))
    }


    private fun dogMessage(age: Int): Int {
        return when {
            age <= 1 -> R.string.dog_age_1
            age <= 10 -> R.string.dog_age_2_10
            age <= 17 -> R.string.dog_age_11_17
            age <= 40 -> R.string.dog_age_18_40
            age <= 59 -> R.string.dog_age_41_59
            else -> R.string.dog_age_60_plus
        }
    }

    private fun catMessage(age: Int): Int {
        return when {
            age <= 1 -> R.string.cat_age_1
            age <= 10 -> R.string.cat_age_2_10
            age <= 17 -> R.string.cat_age_11_17
            age <= 40 -> R.string.cat_age_18_40
            age <= 59 -> R.string.cat_age_41_59
            else -> R.string.cat_age_60_plus
        }
    }

    private fun rabbitMessage(age: Int): Int {
        return when {
            age <= 1 -> R.string.rabbit_age_1
            age <= 10 -> R.string.rabbit_age_2_10
            age <= 17 -> R.string.rabbit_age_11_17
            age <= 40 -> R.string.rabbit_age_18_40
            age <= 59 -> R.string.rabbit_age_41_59
            else -> R.string.rabbit_age_60_plus
        }
    }

}