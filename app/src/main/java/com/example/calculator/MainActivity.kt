package com.example.calculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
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

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Dependency Injection - In a real app, use Hilt or Koin
        val repository = CalculatorRepositoryImpl()
        val viewModel = CalculatorViewModel(
            appendNumberUseCase = AppendNumberUseCase(repository),
            setOperationUseCase = SetOperationUseCase(repository),
            calculateUseCase = CalculateUseCase(repository),
            clearCalculatorUseCase = ClearCalculatorUseCase(repository),
            deleteLastUseCase = DeleteLastUseCase(repository),
            toggleSignUseCase = ToggleSignUseCase(repository),
            addDecimalUseCase = AddDecimalUseCase(repository)
        )

        setContent {
            CalculatorTheme {
                Surface(
                    color = MaterialTheme.colorScheme.background
                ) {
                    CalculatorScreen(viewModel = viewModel)
                }
            }
        }
    }
}
