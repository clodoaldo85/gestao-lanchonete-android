package com.lanchonete.saboretradicao.data.model

data class Venda(
    val id: String = "",
    val produto: String = "",
    val quantidade: Int = 0,
    val valorTotal: Double = 0.0,
    val timestamp: Long = System.currentTimeMillis()
)