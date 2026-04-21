package com.example.calculator.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculator.domain.model.Operation
import com.example.calculator.presentation.components.CalculatorButton
import com.example.calculator.presentation.viewmodel.CalculatorViewModel

@Composable
fun CalculatorScreen(viewModel: CalculatorViewModel) {
    val state = viewModel.state.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Display
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(vertical = 32.dp),
            contentAlignment = Alignment.BottomEnd
        ) {
            Text(
                text = state.display,
                fontSize = 64.sp,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.End,
                modifier = Modifier.fillMaxWidth()
            )
        }

        // Calculator buttons
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Row 1: AC, +/-, %, ÷
            CalculatorRow(
                listOf(
                    "AC" to { viewModel.onClearClick() },
                    "+/-" to { viewModel.onToggleSignClick() },
                    "DEL" to { viewModel.onDeleteClick() },
                    "÷" to { viewModel.onOperationClick(Operation.DIVIDE) }
                ),
                listOf(true, true, true, false)
            )

            // Row 2: 7, 8, 9, ×
            CalculatorRow(
                listOf(
                    "7" to { viewModel.onNumberClick("7") },
                    "8" to { viewModel.onNumberClick("8") },
                    "9" to { viewModel.onNumberClick("9") },
                    "×" to { viewModel.onOperationClick(Operation.MULTIPLY) }
                ),
                listOf(true, true, true, false)
            )

            // Row 3: 4, 5, 6, -
            CalculatorRow(
                listOf(
                    "4" to { viewModel.onNumberClick("4") },
                    "5" to { viewModel.onNumberClick("5") },
                    "6" to { viewModel.onNumberClick("6") },
                    "-" to { viewModel.onOperationClick(Operation.SUBTRACT) }
                ),
                listOf(true, true, true, false)
            )

            // Row 4: 1, 2, 3, +
            CalculatorRow(
                listOf(
                    "1" to { viewModel.onNumberClick("1") },
                    "2" to { viewModel.onNumberClick("2") },
                    "3" to { viewModel.onNumberClick("3") },
                    "+" to { viewModel.onOperationClick(Operation.ADD) }
                ),
                listOf(true, true, true, false)
            )

            // Row 5: 0, ., =
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CalculatorButton(
                    symbol = "0",
                    onClick = { viewModel.onNumberClick("0") },
                    modifier = Modifier
                        .weight(2f)
                        .aspectRatio(2f),
                    isNumber = true
                )
                CalculatorButton(
                    symbol = ".",
                    onClick = { viewModel.onDecimalClick() },
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(1f),
                    isNumber = true
                )
                CalculatorButton(
                    symbol = "=",
                    onClick = { viewModel.onEqualsClick() },
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(1f),
                    isNumber = false
                )
            }
        }
    }
}

@Composable
private fun CalculatorRow(
    buttons: List<Pair<String, () -> Unit>>,
    isNumberList: List<Boolean>
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        buttons.forEachIndexed { index, (symbol, onClick) ->
            CalculatorButton(
                symbol = symbol,
                onClick = onClick,
                modifier = Modifier
                    .weight(1f)
                    .aspectRatio(1f),
                isNumber = isNumberList[index]
            )
        }
    }
}
