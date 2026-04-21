package com.example.calculator.domain.usecase

import com.example.calculator.domain.model.CalculatorState
import com.example.calculator.domain.model.Operation
import com.example.calculator.domain.repository.CalculatorRepository

class SetOperationUseCase(private val repository: CalculatorRepository) {
    operator fun invoke(state: CalculatorState, operation: Operation): CalculatorState {
        return repository.setOperation(state, operation)
    }
}
