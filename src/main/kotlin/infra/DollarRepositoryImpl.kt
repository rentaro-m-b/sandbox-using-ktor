package com.example.infra

import com.example.domain.Dollar
import com.example.domain.DollarRepository

object DollarRepositoryImpl: DollarRepository {
    private val dollars =
        mutableListOf(
            Dollar(100),
            Dollar(110),
            Dollar(120),
            Dollar(150),
        )

    override fun allDollars(): List<Dollar> = dollars

    override fun createDollar(dollar: Dollar) {
        dollars.add(dollar)
    }
}