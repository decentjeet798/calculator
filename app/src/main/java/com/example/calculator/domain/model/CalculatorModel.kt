package com.example.calculator.domain.model

data class CalculatorState(
    val display: String = "0",
    val firstOperand: String = "",
    val secondOperand: String = "",
    val operation: Operation? = null,
    val shouldResetDisplay: Boolean = false
)

enum class Operation {
    ADD, SUBTRACT, MULTIPLY, DIVIDE
}
