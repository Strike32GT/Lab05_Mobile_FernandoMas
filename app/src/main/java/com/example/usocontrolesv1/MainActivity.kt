package com.example.usocontrolesv1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.usocontrolesv1.ui.theme.UsoControlesv4Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            /*Primera App UsoControlerApp() 1er ejercicio*/
            /*BeerApp() 2do ejercicio*/
            /*TipCalculatorApp() 3er ejercicio*/
            PromedioAPP()
        }
    }
}


@Composable
fun UsoControlerApp() {
    var usuario by remember { mutableStateOf("") }
    var clave by remember { mutableStateOf("") }
    var acceso by remember { mutableStateOf(false) }
    var resultado by remember { mutableStateOf("") }

    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally

    ){
        Spacer(modifier = Modifier.height(40.dp))
        Text(
            text = "Mi primera app",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF00897B))
                .padding(12.dp),
        )
        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Usuario",
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = usuario,
            onValueChange = {usuario=it},
            placeholder = {Text("ingrese su usuario")},
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Clave",
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = clave,
            onValueChange = {clave=it},
            placeholder = {Text("ingresa tu clave")},
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {resultado="Usuario: $usuario - ACCESO:  ${if(acceso) "CON" else "SIN"} ACCESO"},
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("OK", fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(8.dp))

        Row (
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ){
            Switch(
                checked = acceso,
                onCheckedChange = {acceso=it},
            )
            Text(text = if(acceso) "CON ACCESO" else "SIN ACCESO")
        }
        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = resultado,
            fontSize = 14.sp,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .wrapContentHeight(Alignment.CenterVertically),
            color = Color.Black
        )
    }

}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    UsoControlesv4Theme {
        /*UsoControlerApp()* 1er ejercicio*/
        /*BeerApp()* 2do ejercicio*/
        /*TipCalculatorApp() 3er ejercicio*/
        PromedioAPP()
}
}