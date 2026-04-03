package com.example.s3_grupo8_interfaz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.s3_grupo8_interfaz.ui.theme.S3_Grupo8_interfazTheme
import java.time.format.TextStyle

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            S3_Grupo8_interfazTheme {
                PaginaPrincipal()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PaginaPrincipal() {
    Column(
        modifier = Modifier.fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "GRUPO 8: TRABAJO SEMANA 3",
            color = MaterialTheme.colorScheme.tertiary,
            style = MaterialTheme.typography.titleLarge
        )


        Spacer(Modifier.height(20.dp))
        Image(painter = painterResource(id = R.drawable.logorestaurant),
                contentDescription = "Logo Presentacion",
                modifier = Modifier.size(150.dp)
        )


        Text(
            text = "RESTAURANTE MIL SABORES",
            color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(Modifier.height(20.dp))
        Text(
            text = "Datos de Reserva",
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.secondary,
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(Modifier.height(10.dp))
        var nombre by remember { mutableStateOf("") }
        TextField(
            value = nombre,
            onValueChange = {nombre = it},
            label = {Text("Nombre Completo") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(10.dp))

        var fecha by remember { mutableStateOf("") }
        TextField(
            value = fecha,
            onValueChange = {fecha = it},
            label = {Text("Fecha (DD/MM/AA)")},
            modifier = Modifier.fillMaxWidth()
        )

    }
}