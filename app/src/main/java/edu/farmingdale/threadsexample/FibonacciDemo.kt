package edu.farmingdale.threadsexample

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun FibonacciDemoWithCoroutine() {
    var input by remember { mutableStateOf("") }
    var result by remember { mutableStateOf<String?>(null) }
    var isWorking by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            label = { Text("Enter n (Coroutine)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            enabled = !isWorking,
            onClick = {
                val n = input.toIntOrNull()
                if (n == null || n < 0) {
                    result = "Invalid number"
                    return@Button
                }

                isWorking = true
                result = "Computing..."

                scope.launch {
                    delay(200L)
                    result = fibonacciCoroutine(n).toString()
                    isWorking = false
                }
            }
        ) {
            Text(if (isWorking) "Working..." else "Compute")
        }

        Spacer(modifier = Modifier.height(8.dp))

        result?.let {
            Text("Result: $it")
        }
    }
}

private fun fibonacciCoroutine(n: Int): Long {
    if (n <= 1) return n.toLong()
    var a = 0L
    var b = 1L
    repeat(n - 1) {
        val t = a + b
        a = b
        b = t
    }
    return b
}