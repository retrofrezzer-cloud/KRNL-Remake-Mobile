package com.example.krnlremake

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { KRNLApp() }
    }
}

@Composable
fun KRNLApp() {
    var code by remember {
        mutableStateOf("print(\"Hello KRNL!\")")
    }
    var output by remember {
        mutableStateOf("Console ready.")
    }
    var tab by remember { mutableStateOf("Editor") }

    val purple = Color(0xFF8B5CF6)
    val panel = Color(0xFF1B1D2B)
    val bg = Color(0xFF10111A)

    MaterialTheme(colorScheme = darkColorScheme(primary = purple)) {
        Column(
            Modifier.fillMaxSize()
                .background(bg)
                .padding(16.dp)
        ) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("⚡ KRNL", fontSize = 25.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White)
                Text("REMAKE MOBILE",
                    color = purple, fontSize = 11.sp)
            }

            Spacer(Modifier.height(20.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Editor", "Console", "Settings").forEach {
                    Button(onClick = { tab = it }) {
                        Text(it)
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            when (tab) {
                "Editor" -> {
                    OutlinedTextField(
                        value = code,
                        onValueChange = { code = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        label = { Text("Lua Script") },
                        textStyle = androidx.compose.ui.text.TextStyle(
                            fontFamily = FontFamily.Monospace,
                            color = Color.White
                        ),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = panel,
                            unfocusedContainerColor = panel
                        )
                    )

                    Spacer(Modifier.height(12.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = {
                                output = "Sandbox: Script diterima. Tidak dieksekusi di Roblox."
                                tab = "Console"
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Default.PlayArrow, null)
                            Text(" RUN DEMO")
                        }

                        Button(onClick = { code = "" }) {
                            Icon(Icons.Default.Delete, null)
                        }
                    }
                }

                "Console" -> {
                    Text(
                        output,
                        color = Color(0xFF86EFAC),
                        fontFamily = FontFamily.Monospace
                    )
                }

                else -> {
                    Text("KRNL Remake Mobile v1.0",
                        color = Color.White)
                    Text("Dark Purple Theme",
                        color = purple)
                    Text("Local Sandbox Mode",
                        color = Color.LightGray)
                }
            }
        }
    }
}
