package com.example.calculator.domain.usecase

import com.example.calculator.domain.model.CalculatorState
import com.example.calculator.domain.repository.CalculatorRepository

class AppendNumberUseCase(private val repository: CalculatorRepository) {
    operator fun invoke(state: CalculatorState, number: String): CalculatorState {
        return repository.appendNumber(state, number)
    }
}
