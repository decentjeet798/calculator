package com.example.calculator.presentation.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.calculator.domain.model.CalculatorState
import com.example.calculator.domain.model.Operation
import com.example.calculator.domain.usecase.AddDecimalUseCase
import com.example.calculator.domain.usecase.AppendNumberUseCase
import com.example.calculator.domain.usecase.CalculateUseCase
import com.example.calculator.domain.usecase.ClearCalculatorUseCase
import com.example.calculator.domain.usecase.DeleteLastUseCase
import com.example.calculator.domain.usecase.SetOperationUseCase
import com.example.calculator.domain.usecase.ToggleSignUseCase

class CalculatorViewModel(
    private val appendNumberUseCase: AppendNumberUseCase,
    private val setOperationUseCase: SetOperationUseCase,
    private val calculateUseCase: CalculateUseCase,
    private val clearCalculatorUseCase: ClearCalculatorUseCase,
    private val deleteLastUseCase: DeleteLastUseCase,
    private val toggleSignUseCase: ToggleSignUseCase,
    private val addDecimalUseCase: AddDecimalUseCase
) : ViewModel() {

    private val _state = mutableStateOf(CalculatorState())
    val state: State<CalculatorState> = _state

    fun onNumberClick(number: String) {
        _state.value = appendNumberUseCase(_state.value, number)
    }

    fun onOperationClick(operation: Operation) {
        _state.value = setOperationUseCase(_state.value, operation)
    }

    fun onEqualsClick() {
        _state.value = calculateUseCase(_state.value)
    }

    fun onClearClick() {
        _state.value = clearCalculatorUseCase()
    }

    fun onDeleteClick() {
        _state.value = deleteLastUseCase(_state.value)
    }

    fun onToggleSignClick() {
        _state.value = toggleSignUseCase(_state.value)
    }

    fun onDecimalClick() {
        _state.value = addDecimalUseCase(_state.value)
    }
}
