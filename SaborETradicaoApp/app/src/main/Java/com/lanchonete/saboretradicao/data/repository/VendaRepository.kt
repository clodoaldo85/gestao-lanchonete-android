package com.lanchonete.saboretradicao.data.repository

import com.lanchonete.saboretradicao.data.model.Venda

class VendaRepository {
    // Simulação de banco de dados (Pode ser substituído por FirebaseFirestore)
    fun salvarVenda(venda: Venda, callback: (Boolean) -> Unit) {
        try {
            // Lógica para enviar ao servidor/nuvem
            println("Venda salva com sucesso: ${venda.produto}")
            callback(true)
        } catch (e: Exception) {
            callback(false)
        }
    }
}