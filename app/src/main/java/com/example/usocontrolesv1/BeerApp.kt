package com.example.usocontrolesv1

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.unit.*


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BeerApp() {
    var expended by remember { mutableStateOf(false) }
    var colors= listOf("Rubia","Ámbar","Negra","Roja")
    var selectedColor by remember { mutableStateOf(colors[0]) }
    var result by remember { mutableStateOf("Marcas sugeridas") }

    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        ExposedDropdownMenuBox(
            expanded = expended,
            onExpandedChange = {expended=!expended}
        ) {
            TextField(
                value = selectedColor,
                onValueChange = {},
                readOnly = true,
                label = { Text("Color de cerveza") },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth(0.8f)
            )
            ExposedDropdownMenu(
                expanded = expended,
                onDismissRequest = {expended=false}
            ) {
                colors.forEach { color ->
                    DropdownMenuItem(
                        text = {Text(color)},
                        onClick = {
                            selectedColor=color
                            expended=false
                        }
                    )
                }
            }
        }
    }
}