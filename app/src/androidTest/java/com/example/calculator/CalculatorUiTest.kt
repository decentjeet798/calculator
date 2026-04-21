package com.example.calculator

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.calculator.data.CalculatorRepositoryImpl
import com.example.calculator.domain.usecase.AddDecimalUseCase
import com.example.calculator.domain.usecase.AppendNumberUseCase
import com.example.calculator.domain.usecase.CalculateUseCase
import com.example.calculator.domain.usecase.ClearCalculatorUseCase
import com.example.calculator.domain.usecase.DeleteLastUseCase
import com.example.calculator.domain.usecase.SetOperationUseCase
import com.example.calculator.domain.usecase.ToggleSignUseCase
import com.example.calculator.presentation.CalculatorScreen
import com.example.calculator.presentation.viewmodel.CalculatorViewModel
import com.example.calculator.ui.theme.CalculatorTheme
import org.junit.Rule
import org.junit.Test

class CalculatorUiTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private fun createViewModel(): CalculatorViewModel {
        val repository = CalculatorRepositoryImpl()
        return CalculatorViewModel(
            appendNumberUseCase = AppendNumberUseCase(repository),
            setOperationUseCase = SetOperationUseCase(repository),
            calculateUseCase = CalculateUseCase(repository),
            clearCalculatorUseCase = ClearCalculatorUseCase(repository),
            deleteLastUseCase = DeleteLastUseCase(repository),
            toggleSignUseCase = ToggleSignUseCase(repository),
            addDecimalUseCase = AddDecimalUseCase(repository)
        )
    }

    private fun setContent() {
        composeTestRule.setContent {
            CalculatorTheme {
                CalculatorScreen(viewModel = createViewModel())
            }
        }
    }

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun testAdditionOfTwoNumbers() {
        // Test: 5 + 3 = 8
        composeTestRule.onNodeWithText("5").performClick()
        composeTestRule.onNodeWithText("+").performClick()
        composeTestRule.onNodeWithText("3").performClick()
        composeTestRule.onNodeWithText("=").performClick()

        // Verify the result is displayed
        composeTestRule.onNodeWithText("8").assertIsDisplayed()
    }

    @Test
    fun testMultiplicationOfTwoNumbers() {
        // Test: 4 × 5 = 20
        composeTestRule.onNodeWithText("4").performClick()
        composeTestRule.onNodeWithText("×").performClick()
        composeTestRule.onNodeWithText("5").performClick()
        composeTestRule.onNodeWithText("=").performClick()

        // Verify the result is displayed
        composeTestRule.onNodeWithText("20").assertIsDisplayed()
    }

    @Test
    fun testAdditionWithZero() {
        // Test: 10 + 0 = 10
        composeTestRule.onNodeWithText("1").performClick()
        composeTestRule.onNodeWithText("0").performClick()
        composeTestRule.onNodeWithText("+").performClick()
        composeTestRule.onNodeWithText("0").performClick()
        composeTestRule.onNodeWithText("=").performClick()

        composeTestRule.onNodeWithText("10").assertIsDisplayed()
    }

    @Test
    fun testMultiplicationByZero() {
        // Test: 100 × 0 = 0
        composeTestRule.onNodeWithText("1").performClick()
        composeTestRule.onNodeWithText("0").performClick()
        composeTestRule.onNodeWithText("0").performClick()
        composeTestRule.onNodeWithText("×").performClick()
        composeTestRule.onNodeWithText("0").performClick()
        composeTestRule.onNodeWithText("=").performClick()

        composeTestRule.onNodeWithText("0").assertIsDisplayed()
    }

    @Test
    fun testClearFunction() {
        // Enter some numbers
        composeTestRule.onNodeWithText("5").performClick()
        composeTestRule.onNodeWithText("+").performClick()
        composeTestRule.onNodeWithText("3").performClick()

        // Clear the calculator
        composeTestRule.onNodeWithText("AC").performClick()

        // After clearing, display should show "0"
        composeTestRule.onNodeWithText("0").assertIsDisplayed()
    }

    @Test
    fun testChainedAddition() {
        // Test: 5 + 3 + 2 = 10
        composeTestRule.onNodeWithText("5").performClick()
        composeTestRule.onNodeWithText("+").performClick()
        composeTestRule.onNodeWithText("3").performClick()
        composeTestRule.onNodeWithText("+").performClick()
        composeTestRule.onNodeWithText("2").performClick()
        composeTestRule.onNodeWithText("=").performClick()

        composeTestRule.onNodeWithText("10").assertIsDisplayed()
    }

    @Test
    fun testChainedMultiplication() {
        // Test: 2 × 3 × 4 = 24
        composeTestRule.onNodeWithText("2").performClick()
        composeTestRule.onNodeWithText("×").performClick()
        composeTestRule.onNodeWithText("3").performClick()
        composeTestRule.onNodeWithText("×").performClick()
        composeTestRule.onNodeWithText("4").performClick()
        composeTestRule.onNodeWithText("=").performClick()

        composeTestRule.onNodeWithText("24").assertIsDisplayed()
    }

    @Test
    fun testAdditionOfNegativeNumbers() {
        // Test: (-5) + 3 = -2
        composeTestRule.onNodeWithText("5").performClick()
        composeTestRule.onNodeWithText("+/-").performClick()
        composeTestRule.onNodeWithText("+").performClick()
        composeTestRule.onNodeWithText("3").performClick()
        composeTestRule.onNodeWithText("=").performClick()

        composeTestRule.onNodeWithText("-2").assertIsDisplayed()
    }

    @Test
    fun testDeleteLast() {
        // Enter 123, then delete last digit
        composeTestRule.onNodeWithText("1").performClick()
        composeTestRule.onNodeWithText("2").performClick()
        composeTestRule.onNodeWithText("3").performClick()
        composeTestRule.onNodeWithText("DEL").performClick()

        composeTestRule.onNodeWithText("12").assertIsDisplayed()
    }

    @Test
    fun testLargeNumberAddition() {
        // Test: 999 + 1 = 1000
        composeTestRule.onNodeWithText("9").performClick()
        composeTestRule.onNodeWithText("9").performClick()
        composeTestRule.onNodeWithText("9").performClick()
        composeTestRule.onNodeWithText("+").performClick()
        composeTestRule.onNodeWithText("1").performClick()
        composeTestRule.onNodeWithText("=").performClick()

        composeTestRule.onNodeWithText("1000").assertIsDisplayed()
    }

    @Test
    fun testLargeNumberMultiplication() {
        // Test: 100 × 10 = 1000
        composeTestRule.onNodeWithText("1").performClick()
        composeTestRule.onNodeWithText("0").performClick()
        composeTestRule.onNodeWithText("0").performClick()
        composeTestRule.onNodeWithText("×").performClick()
        composeTestRule.onNodeWithText("1").performClick()
        composeTestRule.onNodeWithText("0").performClick()
        composeTestRule.onNodeWithText("=").performClick()

        composeTestRule.onNodeWithText("1000").assertIsDisplayed()
    }
}
