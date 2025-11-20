package com.example.domain

interface DollarRepository {
    fun allDollars(): List<Dollar>

    fun createDollar(dollar: Dollar)
}