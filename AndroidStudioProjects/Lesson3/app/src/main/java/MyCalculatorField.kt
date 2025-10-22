package composable

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CalculatorField(label: String, value: MutableState<String>, modifier: Modifier = Modifier) {
    OutlinedTextField(
        value = value.value,
        label = { Text(text = label) },
        colors = TextFieldDefaults.colors(
            focusedTextColor = Color.Blue
        ),
        shape = RoundedCornerShape(8.dp),
        onValueChange = { value.value = it },
        modifier = modifier,
        textStyle = TextStyle.Default.copy(fontSize = 48.sp)
    )
}