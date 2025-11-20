package com.example.usecase

import com.example.domain.Dollar
import com.example.infra.DollarRepositoryImpl

class CreateDollarUseCase {
    fun handle(dollar: Dollar) {
        DollarRepositoryImpl.createDollar(dollar)
    }
}