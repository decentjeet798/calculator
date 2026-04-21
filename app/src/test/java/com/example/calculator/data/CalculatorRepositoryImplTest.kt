package com.example.calculator.data

import com.example.calculator.domain.model.CalculatorState
import com.example.calculator.domain.model.Operation
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class CalculatorRepositoryImplTest {

    private lateinit var repository: CalculatorRepositoryImpl

    @Before
    fun setUp() {
        repository = CalculatorRepositoryImpl()
    }

    @Test
    fun `appendNumber appends to display`() {
        val state = CalculatorState(display = "5")
        val result = repository.appendNumber(state, "3")
        assertEquals("53", result.display)
    }

    @Test
    fun `appendNumber replaces zero`() {
        val state = CalculatorState(display = "0")
        val result = repository.appendNumber(state, "5")
        assertEquals("5", result.display)
    }

    @Test
    fun `clear returns initial state`() {
        val state = CalculatorState(display = "123", firstOperand = "123")
        val result = repository.clear()
        assertEquals("0", result.display)
        assertEquals("", result.firstOperand)
    }

    @Test
    fun `deleteLast removes last character`() {
        val state = CalculatorState(display = "123")
        val result = repository.deleteLast(state)
        assertEquals("12", result.display)
    }

    @Test
    fun `deleteLast returns zero when single digit`() {
        val state = CalculatorState(display = "5")
        val result = repository.deleteLast(state)
        assertEquals("0", result.display)
    }

    @Test
    fun `toggleSign negates positive number`() {
        val state = CalculatorState(display = "5")
        val result = repository.toggleSign(state)
        assertEquals("-5", result.display)
    }

    @Test
    fun `toggleSign negates negative number`() {
        val state = CalculatorState(display = "-5")
        val result = repository.toggleSign(state)
        assertEquals("5", result.display)
    }

    @Test
    fun `addDecimal adds decimal point`() {
        val state = CalculatorState(display = "5")
        val result = repository.addDecimal(state)
        assertEquals("5.", result.display)
    }

    @Test
    fun `addDecimal does not add if decimal exists`() {
        val state = CalculatorState(display = "5.5")
        val result = repository.addDecimal(state)
        assertEquals("5.5", result.display)
    }
}
