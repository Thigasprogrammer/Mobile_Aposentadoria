package com.example.aposenta

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.aposenta.databinding.ActivityMainBinding

const val idadeMasculino = 65
const val idadeFeminino = 62
class MainActivity : AppCompatActivity() {


    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(R.layout.activity_main)
        setContentView(binding.root)

        //Criando os elementos do spinner
        val items = listOf("Masculino", "Feminino")

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, items)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerSexo.adapter = adapter

        //Acionando o evento de clique do botão
        binding.buttonCalcular.setOnClickListener {
            val sexo = binding.spinnerSexo.selectedItem as String //transformar em String
            val idade = binding.editTextIdade.text.toString().toLongOrNull() //toString outra forma de transformar em String
            var result: Long = 0L


            if (idade != null){
                if(sexo.trim() =="Masculino"){
                    result = idadeMasculino - idade
                }else{
                    result = idadeFeminino - idade
                }

                if(result > 0){
                    binding.textViewResult.text="Faltam $result para você se aposentar."
                } else{
                    binding.textViewResult.text="Você já deveria estar aposentado."
                }

            } else{
                binding.textViewResult.text="Informe uma idade"
            }
        }
    }
}