package edu.farmingdale.threadsexample

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import edu.farmingdale.threadsexample.ui.theme.ThreadsExampleTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class CountDownActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ThreadsExampleTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CountDownScreen(
                        onOpenFibonacci = {
                            startActivity(Intent(this, MainActivity::class.java))
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun CountDownScreen(onOpenFibonacci: () -> Unit) {
    var timeLeft by remember { mutableStateOf(10) }
    var isRunning by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Countdown: $timeLeft s",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                if (!isRunning) {
                    isRunning = true
                    scope.launch {
                        while (timeLeft > 0 && isRunning) {
                            delay(1000L)
                            timeLeft--
                        }
                        isRunning = false
                    }
                }
            }
        ) {
            Text("Start")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                isRunning = false
                timeLeft = 10
            }
        ) {
            Text("Reset")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = onOpenFibonacci) {
            Text("Open Fibonacci Demos")
        }
    }
}