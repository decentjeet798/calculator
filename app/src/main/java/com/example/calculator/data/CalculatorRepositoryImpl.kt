package com.example.calculator.data

import com.example.calculator.domain.model.CalculatorState
import com.example.calculator.domain.model.Operation
import com.example.calculator.domain.repository.CalculatorRepository

class CalculatorRepositoryImpl : CalculatorRepository {

    override fun calculate(state: CalculatorState): CalculatorState {
        if (state.firstOperand.isEmpty() || state.operation == null) {
            return state
        }

        val first = state.firstOperand.toDoubleOrNull() ?: return state
        val second = state.secondOperand.toDoubleOrNull() ?: first

        val result = when (state.operation) {
            Operation.ADD -> first + second
            Operation.SUBTRACT -> first - second
            Operation.MULTIPLY -> first * second
            Operation.DIVIDE -> if (second != 0.0) first / second else Double.POSITIVE_INFINITY
            null -> return state
        }

        val formattedResult = if (result == result.toLong().toDouble()) {
            result.toLong().toString()
        } else {
            result.toString()
        }

        return CalculatorState(
            display = formattedResult,
            firstOperand = formattedResult,
            secondOperand = "",
            operation = null,
            shouldResetDisplay = true
        )
    }

    override fun appendNumber(state: CalculatorState, number: String): CalculatorState {
        if (state.shouldResetDisplay) {
            return state.copy(
                display = number,
                shouldResetDisplay = false
            )
        }

        val newDisplay = if (state.display == "0") {
            number
        } else {
            state.display + number
        }

        return state.copy(display = newDisplay)
    }

    override fun setOperation(state: CalculatorState, operation: Operation): CalculatorState {
        return if (state.firstOperand.isEmpty()) {
            state.copy(
                firstOperand = state.display,
                operation = operation,
                shouldResetDisplay = true
            )
        } else {
            val newState = calculate(state)
            newState.copy(
                operation = operation,
                shouldResetDisplay = true
            )
        }
    }

    override fun clear(): CalculatorState {
        return CalculatorState()
    }

    override fun deleteLast(state: CalculatorState): CalculatorState {
        val newDisplay = when {
            state.display.length == 1 -> "0"
            state.display == "0" -> "0"
            else -> state.display.dropLast(1)
        }
        return state.copy(display = newDisplay)
    }

    override fun toggleSign(state: CalculatorState): CalculatorState {
        val currentValue = state.display.toDoubleOrNull() ?: return state
        val newValue = -currentValue
        val formattedValue = if (newValue == newValue.toLong().toDouble()) {
            newValue.toLong().toString()
        } else {
            newValue.toString()
        }
        return state.copy(display = formattedValue)
    }

    override fun addDecimal(state: CalculatorState): CalculatorState {
        if (state.display.contains(".")) {
            return state
        }
        return state.copy(display = state.display + ".")
    }
}
