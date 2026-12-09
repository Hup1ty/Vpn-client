package com.example.vpnclient

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                VpnScreen()
            }
        }
    }
}

@Composable
fun VpnScreen() {
    var isConnected by remember { mutableStateOf(false) }
    var selectedServer by remember { mutableStateOf("Финляндия") }

    val servers = listOf("Финляндия", "Америка", "Германия")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1E1E2C))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = if (isConnected) "Подключено" else "Не подключено",
            color = if (isConnected) Color.Green else Color.Gray,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = { isConnected = !isConnected },
            modifier = Modifier
                .size(200.dp)
                .clip(CircleShape),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isConnected) Color(0xFF4CAF50) else Color(0xFF6200EE)
            )
        ) {
            Text(
                text = if (isConnected) "ВЫКЛ" else "ВКЛ",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(60.dp))

        Text(
            text = "Выберите сервер:",
            color = Color.White,
            fontSize = 18.sp,
            modifier = Modifier.align(Alignment.Start)
        )
        Spacer(modifier = Modifier.height(16.dp))

        servers.forEach { server ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (selectedServer == server) Color(0xFF6200EE) else Color(0xFF2D2D44)
                ),
                onClick = { selectedServer = server }
            ) {
                Text(
                    text = server,
                    color = Color.White,
                    fontSize = 20.sp,
                    modifier = Modifier.padding(20.dp)
                )
            }
        }
    }
}
