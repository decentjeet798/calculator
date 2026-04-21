package com.example.calculator.domain.usecase

import com.example.calculator.domain.model.CalculatorState
import com.example.calculator.domain.repository.CalculatorRepository

class ClearCalculatorUseCase(private val repository: CalculatorRepository) {
    operator fun invoke(): CalculatorState {
        return repository.clear()
    }
}
