package com.example.usecase

import com.example.domain.Dollar
import com.example.infra.DollarRepositoryImpl

class GetAllDollarUseCase {
    fun handle(): List<Dollar> {
        return DollarRepositoryImpl.allDollars()
    }
}