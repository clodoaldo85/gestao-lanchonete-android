package com.lanchonete.saboretradicao.utils

import java.text.NumberFormat
import java.util.Locale

object Formatters {
    fun formatarMoeda(valor: Double): String {
        val ptBr = Locale("pt", "BR")
        return NumberFormat.getCurrencyInstance(ptBr).format(valor)
    }
}