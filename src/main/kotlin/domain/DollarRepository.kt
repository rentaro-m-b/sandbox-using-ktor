package com.example.domain

interface DollarRepository {
    fun allDollars(): List<Dollar>

    fun addDollar(dollar: Dollar)
}