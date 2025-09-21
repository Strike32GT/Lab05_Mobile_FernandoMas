package com.example.usocontrolesv1

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.unit.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TipCalculatorApp() {
//Utilizo variables en ingles
//Para una mejor practica

    var amountInput by remember { mutableStateOf("") }
    var peopleInput by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }
    var tipOptions = listOf(5,10,15,20)
    var selectedTip by remember { mutableStateOf(tipOptions[0]) }

    var tipAmount by remember { mutableStateOf(0.0) }
    var totalAmount by remember { mutableStateOf(0.0) }
    var perPerson by remember { mutableStateOf(0.0) }

    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ){
        Text("Calculadora de Propindas", fontSize = 22.sp)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = amountInput,
            onValueChange = {amountInput=it},
            label = {Text("Monto de la cuenta")},
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = {expanded=!expanded}
        ) {
            TextField(
                value = "$selectedTip%",
                onValueChange = {},
                readOnly = true,
                label = {Text("Propina")},
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = {expanded=false}
            ) {
                tipOptions.forEach { option ->
                    DropdownMenuItem(
                        text = {Text("$option%")},
                        onClick = {
                            selectedTip=option
                            expanded=false
                        }
                    )
                }
            }
        }


    Spacer(modifier = Modifier.height(12.dp))

    OutlinedTextField(
        value = peopleInput,
        onValueChange = {peopleInput=it},
        label = {Text("Numero de Personas")},
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(modifier = Modifier.height(16.dp))


    Button(
        onClick = {
            val amount=amountInput.toDoubleOrNull()?:0.0
            val people=peopleInput.toIntOrNull()?:1

            tipAmount=amount*selectedTip/100
            totalAmount=amount+tipAmount
            perPerson=if (people>0) totalAmount / people else 0.0
        }) {
        Text("Calcular")
       }

       Spacer(modifier = Modifier.height(20.dp))

       Text("Propina: S/. %.2f".format(tipAmount))
       Text("Total a pagar: S/. %.2f".format(totalAmount))
       Text("Por persona: S/. %.2f".format(perPerson))


    }
}