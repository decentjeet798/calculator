package com.example.calculator.domain

import com.example.calculator.data.CalculatorRepositoryImpl
import com.example.calculator.domain.model.CalculatorState
import com.example.calculator.domain.model.Operation
import com.example.calculator.domain.usecase.CalculateUseCase
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class AdditionAndMultiplicationTest {

    private lateinit var calculateUseCase: CalculateUseCase

    @Before
    fun setUp() {
        val repository = CalculatorRepositoryImpl()
        calculateUseCase = CalculateUseCase(repository)
    }

    // ==================== ADDITION TESTS ====================

    @Test
    fun `add two positive numbers`() {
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
    fun `add two negative numbers`() {
        val state = CalculatorState(
            display = "-5",
            firstOperand = "-3",
            secondOperand = "-5",
            operation = Operation.ADD
        )
        val result = calculateUseCase(state)
        assertEquals("-8", result.display)
    }

    @Test
    fun `add positive and negative number`() {
        val state = CalculatorState(
            display = "-5",
            firstOperand = "10",
            secondOperand = "-5",
            operation = Operation.ADD
        )
        val result = calculateUseCase(state)
        assertEquals("5", result.display)
    }

    @Test
    fun `add zero to number`() {
        val state = CalculatorState(
            display = "0",
            firstOperand = "42",
            secondOperand = "0",
            operation = Operation.ADD
        )
        val result = calculateUseCase(state)
        assertEquals("42", result.display)
    }

    @Test
    fun `add two zeros`() {
        val state = CalculatorState(
            display = "0",
            firstOperand = "0",
            secondOperand = "0",
            operation = Operation.ADD
        )
        val result = calculateUseCase(state)
        assertEquals("0", result.display)
    }

    @Test
    fun `add large numbers`() {
        val state = CalculatorState(
            display = "999999",
            firstOperand = "1000000",
            secondOperand = "999999",
            operation = Operation.ADD
        )
        val result = calculateUseCase(state)
        assertEquals("1999999", result.display)
    }

    @Test
    fun `add decimal numbers`() {
        val state = CalculatorState(
            display = "2.5",
            firstOperand = "3.5",
            secondOperand = "2.5",
            operation = Operation.ADD
        )
        val result = calculateUseCase(state)
        assertEquals("6", result.display)  // Formatted as integer since result is whole number
    }

    @Test
    fun `add number to itself`() {
        val state = CalculatorState(
            display = "7",
            firstOperand = "7",
            secondOperand = "7",
            operation = Operation.ADD
        )
        val result = calculateUseCase(state)
        assertEquals("14", result.display)
    }

    // ==================== MULTIPLICATION TESTS ====================

    @Test
    fun `multiply two positive numbers`() {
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
    fun `multiply two negative numbers`() {
        val state = CalculatorState(
            display = "-4",
            firstOperand = "-5",
            secondOperand = "-4",
            operation = Operation.MULTIPLY
        )
        val result = calculateUseCase(state)
        assertEquals("20", result.display)
    }

    @Test
    fun `multiply positive and negative number`() {
        val state = CalculatorState(
            display = "-3",
            firstOperand = "5",
            secondOperand = "-3",
            operation = Operation.MULTIPLY
        )
        val result = calculateUseCase(state)
        assertEquals("-15", result.display)
    }

    @Test
    fun `multiply by zero`() {
        val state = CalculatorState(
            display = "0",
            firstOperand = "100",
            secondOperand = "0",
            operation = Operation.MULTIPLY
        )
        val result = calculateUseCase(state)
        assertEquals("0", result.display)
    }

    @Test
    fun `multiply zero by number`() {
        val state = CalculatorState(
            display = "50",
            firstOperand = "0",
            secondOperand = "50",
            operation = Operation.MULTIPLY
        )
        val result = calculateUseCase(state)
        assertEquals("0", result.display)
    }

    @Test
    fun `multiply by one`() {
        val state = CalculatorState(
            display = "1",
            firstOperand = "42",
            secondOperand = "1",
            operation = Operation.MULTIPLY
        )
        val result = calculateUseCase(state)
        assertEquals("42", result.display)
    }

    @Test
    fun `multiply large numbers`() {
        val state = CalculatorState(
            display = "1000",
            firstOperand = "999",
            secondOperand = "1000",
            operation = Operation.MULTIPLY
        )
        val result = calculateUseCase(state)
        assertEquals("999000", result.display)
    }

    @Test
    fun `multiply decimal numbers`() {
        val state = CalculatorState(
            display = "2.5",
            firstOperand = "4.0",
            secondOperand = "2.5",
            operation = Operation.MULTIPLY
        )
        val result = calculateUseCase(state)
        assertEquals("10", result.display)  // Formatted as integer since result is whole number
    }

    @Test
    fun `multiply number by itself`() {
        val state = CalculatorState(
            display = "5",
            firstOperand = "5",
            secondOperand = "5",
            operation = Operation.MULTIPLY
        )
        val result = calculateUseCase(state)
        assertEquals("25", result.display)
    }

    @Test
    fun `multiply small decimals`() {
        val state = CalculatorState(
            display = "0.1",
            firstOperand = "0.1",
            secondOperand = "0.1",
            operation = Operation.MULTIPLY
        )
        val result = calculateUseCase(state)
        assertEquals("0.010000000000000002", result.display)
    }
}
