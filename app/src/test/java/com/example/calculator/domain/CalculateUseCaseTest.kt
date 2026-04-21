package com.example.calculator.domain

import com.example.calculator.data.CalculatorRepositoryImpl
import com.example.calculator.domain.model.CalculatorState
import com.example.calculator.domain.model.Operation
import com.example.calculator.domain.usecase.CalculateUseCase
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class CalculateUseCaseTest {

    private lateinit var calculateUseCase: CalculateUseCase

    @Before
    fun setUp() {
        val repository = CalculatorRepositoryImpl()
        calculateUseCase = CalculateUseCase(repository)
    }

    @Test
    fun `add two numbers correctly`() {
        val state = CalculatorState(
            display = "5",
            firstOperand = "3",
            secondOperand = "5",
            operation = Operation.ADD
        )
        val result = calculateUseCase(state)
        assertEquals("8", result.display)
    }

    @Test
    fun `subtract two numbers correctly`() {
        val state = CalculatorState(
            display = "3",
            firstOperand = "10",
            secondOperand = "3",
            operation = Operation.SUBTRACT
        )
        val result = calculateUseCase(state)
        assertEquals("7", result.display)
    }

    @Test
    fun `multiply two numbers correctly`() {
        val state = CalculatorState(
            display = "4",
            firstOperand = "5",
            secondOperand = "4",
            operation = Operation.MULTIPLY
        )
        val result = calculateUseCase(state)
        assertEquals("20", result.display)
    }

    @Test
    fun `divide two numbers correctly`() {
        val state = CalculatorState(
            display = "2",
            firstOperand = "10",
            secondOperand = "2",
            operation = Operation.DIVIDE
        )
        val result = calculateUseCase(state)
        assertEquals("5", result.display)
    }

    @Test
    fun `return same state when operation is null`() {
        val state = CalculatorState(display = "5")
        val result = calculateUseCase(state)
        assertEquals("5", result.display)
    }
}
