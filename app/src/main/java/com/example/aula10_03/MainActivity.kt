package com.example.aula10_03

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    // App inicia aqui

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TelaHome()
        }
    }
}

@Composable
fun TelaHome() {

    var display by remember { mutableStateOf("0") }
    var firstNumber by remember { mutableStateOf(0.0) }
    var operation by remember { mutableStateOf("") }
    var isNewNumber by remember { mutableStateOf(true) }

    fun appendDigit(digit: String) {
        if (isNewNumber) {
            display = digit
            isNewNumber = false
        } else {
            display += digit
        }
    }

    fun compute() {
        val second = display.toDouble()
        val result = when (operation) {
            "+" -> firstNumber + second
            "-" -> firstNumber - second
            "*" -> firstNumber * second
            "/" -> if (second != 0.0) firstNumber / second else 0.0
            else -> second
        }
        display = result.toString()
        operation = ""
        isNewNumber = true
    }

    fun setOperation(op: String) {
        if (operation.isNotEmpty()) {
            compute()
        }
        firstNumber = display.toDouble()
        operation = op
        isNewNumber = true
    }

    fun clear() {
        display = "0"
        firstNumber = 0.0
        operation = ""
        isNewNumber = true
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .background(Color(0xFF9C27B0))
                .fillMaxWidth()
                .height(40.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {}
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
                .background(Color.Black),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = display,
                fontSize = 40.sp,
                color = White,
                modifier = Modifier.padding(end = 16.dp)
            )
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(Color.DarkGray)
        ) {
            Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                Button(
                    onClick = { appendDigit("7") },
                    modifier = Modifier.weight(1f).fillMaxHeight().padding(5.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF9C27B0)
                    )
                ) {
                    Text(text = "7", color = White, fontSize = 32.sp)
                }
                Button(
                    onClick = { appendDigit("8") },
                    modifier = Modifier.weight(1f).fillMaxHeight().padding(5.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF9C27B0)
                    )
                ) {
                    Text(text = "8", color = White, fontSize = 32.sp)
                }
                Button(
                    onClick = { appendDigit("9") },
                    modifier = Modifier.weight(1f).fillMaxHeight().padding(5.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF9C27B0)
                    )
                ) {
                    Text(text = "9", color = White, fontSize = 32.sp)
                }
                Button(
                    onClick = { setOperation("/") },
                    modifier = Modifier.weight(1f).fillMaxHeight().padding(5.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF9C27B0)
                    )
                ) {
                    Text(text = "/", color = White, fontSize = 32.sp)
                }
            }
            Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                Button(
                    onClick = { appendDigit("4") },
                    modifier = Modifier.weight(1f).fillMaxHeight().padding(5.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF9C27B0)
                    )
                ) {
                    Text(text = "4", color = White, fontSize = 32.sp)
                }
                Button(
                    onClick = { appendDigit("5") },
                    modifier = Modifier.weight(1f).fillMaxHeight().padding(5.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF9C27B0)
                    )
                ) {
                    Text(text = "5", color = White, fontSize = 32.sp)
                }
                Button(
                    onClick = { appendDigit("6") },
                    modifier = Modifier.weight(1f).fillMaxHeight().padding(5.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF9C27B0)
                    )
                ) {
                    Text(text = "6", color = White, fontSize = 32.sp)
                }
                Button(
                    onClick = { setOperation("*") },
                    modifier = Modifier.weight(1f).fillMaxHeight().padding(5.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF9C27B0)
                    )
                ) {
                    Text(text = "*", color = White, fontSize = 32.sp)
                }
            }
            Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                Button(
                    onClick = { appendDigit("1") },
                    modifier = Modifier.weight(1f).fillMaxHeight().padding(5.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF9C27B0)
                    )
                ) {
                    Text(text = "1", color = White, fontSize = 32.sp)
                }
                Button(
                    onClick = { appendDigit("2") },
                    modifier = Modifier.weight(1f).fillMaxHeight().padding(5.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF9C27B0)
                    )
                ) {
                    Text(text = "2", color = White, fontSize = 32.sp)
                }
                Button(
                    onClick = { appendDigit("3") },
                    modifier = Modifier.weight(1f).fillMaxHeight().padding(5.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF9C27B0)
                    )
                ) {
                    Text(text = "3", color = White, fontSize = 32.sp)
                }
                Button(
                    onClick = { setOperation("-") },
                    modifier = Modifier.weight(1f).fillMaxHeight().padding(5.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF9C27B0)
                    )
                ) {
                    Text(text = "-", color = White, fontSize = 32.sp)
                }
            }
            Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                Button(
                    onClick = { clear() },
                    modifier = Modifier.weight(1f).fillMaxHeight().padding(5.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF9C27B0)
                    )
                ) {
                    Text(text = "C", color = White, fontSize = 32.sp)
                }
                Button(
                    onClick = { appendDigit("0") },
                    modifier = Modifier.weight(1f).fillMaxHeight().padding(5.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF9C27B0)
                    )
                ) {
                    Text(text = "0", color = White, fontSize = 32.sp)
                }
                Button(
                    onClick = { compute() },
                    modifier = Modifier.weight(1f).fillMaxHeight().padding(5.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF9C27B0)
                    )
                ) {
                    Text(text = "=", color = White, fontSize = 32.sp)
                }
                Button(
                    onClick = { setOperation("+") },
                    modifier = Modifier.weight(1f).fillMaxHeight().padding(5.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF9C27B0)
                    )
                ) {
                    Text(text = "+", color = White, fontSize = 32.sp)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewHome(){
    TelaHome()
}