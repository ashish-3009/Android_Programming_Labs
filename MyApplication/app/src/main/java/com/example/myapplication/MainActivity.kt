package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    calculatorUI(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun calculatorUI(modifier: Modifier = Modifier) {
    var num1 by remember { mutableStateOf("") }
    var num2 by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .padding(16.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TextField(
            value = num1,
            onValueChange = { num1 = it },
            label = { Text("Number 1") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        TextField(
            value = num2,
            onValueChange = { num2 = it },
            label = { Text("Number 2") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            val n1 = num1.toIntOrNull()
            val n2 = num2.toIntOrNull()
            result = if (n1 != null && n2 != null) (n1 + n2).toString() else "Invalid input"
        }, modifier = Modifier.fillMaxWidth()) { Text("Addition") }

        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = {
            val n1 = num1.toIntOrNull()
            val n2 = num2.toIntOrNull()
            result = if (n1 != null && n2 != null) (n1 - n2).toString() else "Invalid input"
        }, modifier = Modifier.fillMaxWidth()) { Text("Subtraction") }

        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = {
            val n1 = num1.toIntOrNull()
            val n2 = num2.toIntOrNull()
            result = if (n1 != null && n2 != null) (n1 * n2).toString() else "Invalid input"
        }, modifier = Modifier.fillMaxWidth()) { Text("Multiplication") }

        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = {
            val n1 = num1.toIntOrNull()
            val n2 = num2.toIntOrNull()
            result = if (n1 != null && n2 != null) {
                if (n2 != 0) (n1 % n2).toString() else "Cannot divide by 0"
            } else "Invalid input"
        }, modifier = Modifier.fillMaxWidth()) { Text("Division") }

        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Result: $result")
    }
}

@Preview(showBackground = true)
@Composable
fun CalculatorPreview() {
    MyApplicationTheme {
        calculatorUI()
    }
}
