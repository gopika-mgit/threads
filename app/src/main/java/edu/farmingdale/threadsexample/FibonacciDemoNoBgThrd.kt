package edu.farmingdale.threadsexample

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun FibonacciDemoNoBgThrd() {
    var input by remember { mutableStateOf("") }
    var result by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            label = { Text("Enter n (No BG Thread)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                val n = input.toIntOrNull()
                result = if (n != null && n >= 0) {
                    fibonacciNoBg(n).toString()
                } else {
                    "Invalid number"
                }
            }
        ) {
            Text("Compute")
        }

        Spacer(modifier = Modifier.height(8.dp))

        result?.let {
            Text("Result: $it")
        }
    }
}

private fun fibonacciNoBg(n: Int): Long {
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