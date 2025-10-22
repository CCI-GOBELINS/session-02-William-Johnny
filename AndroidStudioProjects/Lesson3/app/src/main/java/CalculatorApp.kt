package composable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.text.split

fun calculate(equation: String): String {
    val tokens = equation.split(" ").filter { it.isNotBlank() }.toMutableList()
    val symbolsList = listOf("+", "-", "*", "/")

    if (tokens.size == 1) return tokens[0]

    fun isNumber(value: String): Boolean = value.toDoubleOrNull() != null

    val multDivIndex = tokens.indexOfFirst { it == "*" || it == "/" }
    if (multDivIndex != -1) {
        if (multDivIndex - 1 < 0 || multDivIndex + 1 >= tokens.size) {
            return "Error: invalid expression"
        }

        val leftToken = tokens[multDivIndex - 1]
        val rightToken = tokens[multDivIndex + 1]

        if (!isNumber(leftToken) || !isNumber(rightToken)) {
            return "Error: invalid operands"
        }

        val left = leftToken.toDouble()
        val right = rightToken.toDouble()

        val result = when (tokens[multDivIndex]) {
            "*" -> left * right
            "/" -> left / right
            else -> error("Unexpected operator")
        }

        val newTokens = tokens.toMutableList()
        newTokens[multDivIndex - 1] = result.toString()
        newTokens.removeAt(multDivIndex)
        newTokens.removeAt(multDivIndex)
        return calculate(newTokens.joinToString(" "))
    }

    val addSubIndex = tokens.indexOfFirst { it == "+" || it == "-" }
    if (addSubIndex != -1) {
        if (addSubIndex - 1 < 0 || addSubIndex + 1 >= tokens.size) {
            return "Error: invalid expression"
        }

        val leftToken = tokens[addSubIndex - 1]
        val rightToken = tokens[addSubIndex + 1]

        if (!isNumber(leftToken) || !isNumber(rightToken)) {
            return "Error: invalid operands"
        }

        val left = leftToken.toDouble()
        val right = rightToken.toDouble()

        val result = when (tokens[addSubIndex]) {
            "+" -> left + right
            "-" -> left - right
            else -> error("Unexpected operator")
        }

        val newTokens = tokens.toMutableList()
        newTokens[addSubIndex - 1] = result.toString()
        newTokens.removeAt(addSubIndex)
        newTokens.removeAt(addSubIndex)
        return calculate(newTokens.joinToString(" "))
    }

    return "Error"
}

@Composable
fun MyCalculator(modifier: Modifier = Modifier) {
    val equation = remember { mutableStateOf("") }

    val buttonRows = listOf(
        listOf("7", "8", "9", "/"),
        listOf("4", "5", "6", "*"),
        listOf("1", "2", "3", "-"),
        listOf("0", "C", "=", "+")
    )

    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        CalculatorField(
            label = "",
            value = equation,
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
        )

        buttonRows.forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                row.forEach { label ->
                    CalculatorButton(
                        label = label,
                        onClick = {
                            when (label) {
                                "C" -> equation.value = ""
                                "=" -> equation.value = calculate(equation.value)
                                "+", "-", "*", "/" -> equation.value += " $label "
                                else -> equation.value += label
                            }
                        }
                    )
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun MyCalculatorPreview() {
    MyCalculator()
}
