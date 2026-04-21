package com.example.calculator.domain.repository

import com.example.calculator.domain.model.CalculatorState
import com.example.calculator.domain.model.Operation

interface CalculatorRepository {
    fun calculate(state: CalculatorState): CalculatorState
    fun appendNumber(state: CalculatorState, number: String): CalculatorState
    fun setOperation(state: CalculatorState, operation: Operation): CalculatorState
    fun clear(): CalculatorState
    fun deleteLast(state: CalculatorState): CalculatorState
    fun toggleSign(state: CalculatorState): CalculatorState
    fun addDecimal(state: CalculatorState): CalculatorState
}
