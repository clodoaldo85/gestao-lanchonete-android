package com.lanchonete.saboretradicao.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.lanchonete.saboretradicao.data.model.Venda

class VendaViewModel : ViewModel() {
    private val _status = MutableLiveData<String>()
    val status: LiveData<String> = _status

    fun registrarVenda(produto: String, qtd: String, preco: Double) {
        val quantidade = qtd.toIntOrNull() ?: 0
        if (produto.isEmpty() || quantidade <= 0) {
            _status.value = "Dados Inválidos"
            return
        }
        // Lógica de cálculo e sucesso
        _status.value = "Venda de $produto salva!"
    }
}