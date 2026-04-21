package com.example.calculator.domain.usecase

import com.example.calculator.domain.model.CalculatorState
import com.example.calculator.domain.repository.CalculatorRepository

class ToggleSignUseCase(private val repository: CalculatorRepository) {
    operator fun invoke(state: CalculatorState): CalculatorState {
        return repository.toggleSign(state)
    }
}
