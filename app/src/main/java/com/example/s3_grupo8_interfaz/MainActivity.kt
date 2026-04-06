package com.example.s3_grupo8_interfaz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.s3_grupo8_interfaz.ui.theme.S3_Grupo8_interfazTheme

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
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "GRUPO 8: TRABAJO SEMANA 3" +
                    "\nIntegrantes\n" +
                    "\nAngelo Ccama Condori" +
                    "\nJorcaef Vicente Rivera Cusihuaman" +
                    "\nMedalith Luz Muñoz Achahui" +
                    "\nJose Leonardo Cruz Gonzales",
            color = MaterialTheme.colorScheme.tertiary,
            fontSize = 13.sp
        )

        Spacer(Modifier.height(8.dp))
        Image(
            painter = painterResource(id = R.drawable.logorestaurant),
            contentDescription = "Logo",
            modifier = Modifier.size(85.dp)
        )

        Text(
            text = "RESTAURANTE MIL SABORES",
            color = MaterialTheme.colorScheme.primary,
            fontSize = 18.sp
        )

        Spacer(Modifier.height(12.dp))
        Text(
            text = "Datos de Reserva",
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFF00796B),
            fontSize = 14.sp
        )
        Spacer(Modifier.height(10.dp))
        var nombre by remember { mutableStateOf("") }
        TextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre Completo", fontSize = 12.sp) },
            modifier = Modifier.fillMaxWidth(),
            textStyle = TextStyle(fontWeight = FontWeight.Normal, fontSize = 16.sp),
            singleLine = true
        )

        Spacer(Modifier.height(5.dp))
        var fecha by remember { mutableStateOf("") }
        TextField(
            value = fecha,
            onValueChange = { fecha = it },
            label = { Text("Fecha (DD/MM/AA)", fontSize = 12.sp) },
            modifier = Modifier.fillMaxWidth(),
            textStyle = TextStyle(fontWeight = FontWeight.Normal, fontSize = 16.sp),
            singleLine = true
        )

        Spacer(Modifier.height(15.dp))
        Text(
            text = "Destalles de Reserva:",
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFF00796B),
            fontSize = 14.sp
        )
        Spacer(Modifier.height(5.dp))
        Row(Modifier.fillMaxWidth()) {
            Text("Plato", Modifier.weight(1f),
                color = Color.Gray,
                fontSize = 11.sp)
            Text("Cantidad", Modifier.width(90.dp),
                color = Color.Gray,
                fontSize = 11.sp)
        }

        var opcion1 by remember { mutableStateOf("Seleccionar Plato") }
        var cantidad1 by remember { mutableStateOf("") }
        var menu1 by remember { mutableStateOf(false) }

        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            Box(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.clickable { menu1 = true }.padding(vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = opcion1, modifier = Modifier.weight(1f), fontSize = 13.sp)
                    Text(text = "▼", fontSize = 10.sp, color = Color.Gray)
                }
                DropdownMenu(expanded = menu1, onDismissRequest = { menu1 = false }) {
                    DropdownMenuItem(text = { Text("Ceviche - S/. 20") }, onClick = { opcion1 = "Ceviche"; menu1 = false })
                    DropdownMenuItem(text = { Text("Lomo Saltado - S/. 30") }, onClick = { opcion1 = "Lomo Saltado"; menu1 = false })
                    DropdownMenuItem(text = { Text("Aji de Gallina - S/. 20") }, onClick = { opcion1 = "Aji de Gallina"; menu1 = false })
                    DropdownMenuItem(text = { Text("Rocoto Relleno - S/. 10") }, onClick = { opcion1 = "Rocoto Relleno"; menu1 = false })
                }
            }
            Spacer(Modifier.width(10.dp))
            TextField(
                value = cantidad1,
                onValueChange = { cantidad1 = it },
                modifier = Modifier.width(90.dp).height(50.dp),
                textStyle = TextStyle(fontSize = 15.sp, fontWeight = FontWeight.Normal),
                singleLine = true
            )
        }

        var opcion2 by remember { mutableStateOf("Seleccionar Plato") }
        var cantidad2 by remember { mutableStateOf("") }
        var menu2 by remember { mutableStateOf(false) }

        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            Box(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.clickable { menu2 = true }.padding(vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = opcion2,
                        modifier = Modifier.weight(1f),
                        fontSize = 13.sp)
                    Text(text = "▼",
                        fontSize = 10.sp,
                        color = Color.Gray)
                }
                DropdownMenu(expanded = menu2, onDismissRequest = { menu2 = false }) {
                    DropdownMenuItem(text = { Text("Ceviche - S/. 20") },
                        onClick = { opcion2 = "Ceviche"; menu2 = false })
                    DropdownMenuItem(text = { Text("Lomo Saltado - S/. 30") },
                        onClick = { opcion2 = "Lomo Saltado"; menu2 = false })
                    DropdownMenuItem(text = { Text("Aji de Gallina - S/. 20") },
                        onClick = { opcion2 = "Aji de Gallina"; menu2 = false })
                    DropdownMenuItem(text = { Text("Rocoto Relleno - S/. 10") },
                        onClick = { opcion2 = "Rocoto Relleno"; menu2 = false })
                }
            }
            Spacer(Modifier.width(10.dp))
            TextField(
                value = cantidad2,
                onValueChange = { cantidad2 = it },
                modifier = Modifier.width(90.dp).height(50.dp),
                textStyle = TextStyle(fontSize = 15.sp, fontWeight = FontWeight.Normal),
                singleLine = true
            )
        }
        val p1 = if (opcion1 == "Ceviche") 20
        else if (opcion1 == "Lomo Saltado") 30
        else if (opcion1 == "Aji de Gallina") 20
        else if (opcion1 == "Rocoto Relleno") 10
        else 0
        val p2 = if (opcion2 == "Ceviche") 20
        else if (opcion2 == "Lomo Saltado") 30
        else if (opcion2 == "Aji de Gallina") 20
        else if (opcion2 == "Rocoto Relleno") 10
        else 0
        val total = (cantidad1.toIntOrNull() ?: 0) * p1 + (cantidad2.toIntOrNull() ?: 0) * p2

        // --- INICIO PARTE MEDALITH (Bebidas) ---
        Spacer(Modifier.height(15.dp))
        Text(
            text = "Detalle de Bebidas:",
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFF00796B),
            fontSize = 14.sp
        )
        Spacer(Modifier.height(5.dp))
        Row(Modifier.fillMaxWidth()) {
            Text("Bebida", Modifier.weight(1f),
                color = Color.Gray,
                fontSize = 11.sp)
            Text("Cantidad", Modifier.width(90.dp),
                color = Color.Gray,
                fontSize = 11.sp)
        }

        var opcionBebida by remember { mutableStateOf("Seleccionar Bebida") }
        var cantidadBebida by remember { mutableStateOf("") }
        var menuBebida by remember { mutableStateOf(false) }

        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            Box(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.clickable { menuBebida = true }.padding(vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = opcionBebida, modifier = Modifier.weight(1f), fontSize = 13.sp)
                    Text(text = "▼", fontSize = 10.sp, color = Color.Gray)
                }
                DropdownMenu(expanded = menuBebida, onDismissRequest = { menuBebida = false }) {
                    DropdownMenuItem(text = { Text("Gaseosa 1L - S/. 5.00") },
                        onClick = { opcionBebida = "Gaseosa 1L"; menuBebida = false })
                    DropdownMenuItem(text = { Text("Gaseosa 2L - S/. 10.00") },
                        onClick = { opcionBebida = "Gaseosa 2L"; menuBebida = false })
                    DropdownMenuItem(text = { Text("Agua - S/. 2.00") },
                        onClick = { opcionBebida = "Agua"; menuBebida = false })
                }
            }
            Spacer(Modifier.width(10.dp))
            TextField(
                value = cantidadBebida,
                onValueChange = { cantidadBebida = it },
                modifier = Modifier.width(90.dp).height(50.dp),
                textStyle = TextStyle(fontSize = 15.sp, fontWeight = FontWeight.Normal),
                singleLine = true
            )
        }

        val pBebida = if (opcionBebida == "Gaseosa 1L") 5
        else if (opcionBebida == "Gaseosa 2L") 10
        else if (opcionBebida == "Agua") 2
        else 0

        val totalFinal = (cantidad1.toIntOrNull() ?: 0) * p1 +
                (cantidad2.toIntOrNull() ?: 0) * p2 +
                (cantidadBebida.toIntOrNull() ?: 0) * pBebida

        var montoTotal by remember { mutableStateOf(0) }

        Spacer(Modifier.height(20.dp))

        Text(
            text = "Total a pagar:",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            color = Color(0xFF00796B),
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
        )

        Spacer(Modifier.height(5.dp))

        Text(
            text = "S/ $montoTotal",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.primary,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(15.dp))

        Button(
            onClick = { montoTotal = totalFinal },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Calcular monto a pagar")
        }
    }
}