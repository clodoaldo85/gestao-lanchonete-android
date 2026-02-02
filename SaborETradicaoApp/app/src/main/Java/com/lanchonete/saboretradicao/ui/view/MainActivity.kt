package com.lanchonete.saboretradicao.ui.view

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.lanchonete.saboretradicao.databinding.ActivityMainBinding
import com.lanchonete.saboretradicao.ui.viewmodel.VendaViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: VendaViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this).get(VendaViewModel::class.java)

        binding.btnSalvar.setOnClickListener {
            val produto = binding.etProduto.text.toString()
            val qtd = binding.etQuantidade.text.toString()
            // Preço fictício para exemplo
            viewModel.registrarVenda(produto, qtd, 5.50)
        }

        viewModel.status.observe(this) { mensagem ->
            Toast.makeText(this, mensagem, Toast.LENGTH_SHORT).show()
        }
    }
}