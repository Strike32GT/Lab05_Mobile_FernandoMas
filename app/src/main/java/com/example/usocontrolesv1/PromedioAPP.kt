package com.example.usocontrolesv1

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun PromedioAPP() {
    var listaAlumnos by remember {mutableStateOf(mutableListOf<Alumno>())}
    var nombreAlumno by remember { mutableStateOf("") }
    var examanes by remember { mutableStateOf(List(4){""}) }
    var lab by remember { mutableStateOf(List(8){""}) }
    var mostrarResultado by remember { mutableStateOf(false) }
    var alumnosCalculado by remember { mutableStateOf<Alumno?>(null) }
    var currentPage by remember { mutableStateOf(1) }

    var notaSusti by remember { mutableStateOf("") }
    var mostrarResultadosSusti by remember {mutableStateOf(false)}
    var resultadoSusti by remember { mutableStateOf<Pair<Double, String>?>(null) }

    Column (modifier = Modifier.padding(16.dp)){
        when(currentPage){
            1->{
                Spacer(Modifier.height(12.dp))
                Text("Registro de Alumno", style = MaterialTheme.typography.titleLarge)

                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = nombreAlumno,
                    onValueChange = {nombreAlumno=it},
                    label = {Text("Nombre del alumno")},
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(12.dp))
                Text("Examenes (4)")

                examanes.forEachIndexed { i, valor ->
                    OutlinedTextField(
                        value = valor,
                        onValueChange = { nuevoValor ->
                            val nuevaLista=examanes.toMutableList()
                            nuevaLista[i]=nuevoValor
                            examanes=nuevaLista
                            resultadoSusti=null
                            mostrarResultadosSusti=false
                        },
                        label = {Text("Examen ${i+1}")},
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp)
                    )
                }
                Spacer(Modifier.height(16.dp))
                Button(onClick = {currentPage=2}) {
                    Text("Next Page -> Laboratorios")
                }
            }

            2->{
                Spacer(Modifier.height(12.dp))
                Text("Laboratorios(8)", style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(12.dp))
                lab.forEachIndexed { i, valor->
                    OutlinedTextField(
                        value = valor,
                        onValueChange = {nuevoValor ->
                            val nuevaLista=lab.toMutableList()
                            nuevaLista[i]=nuevoValor
                            lab=nuevaLista
                            resultadoSusti=null
                            mostrarResultadosSusti=false
                        },
                        label = {Text("Laboratorio ${i+1}")},
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp)
                    )
                }

                Spacer(Modifier.height(16.dp))
                Row (
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ){
                    Button(onClick = {currentPage=1}){
                        Text("<-Back")
                    }

                    Button(onClick = {
                        val notasExamen=examanes.mapNotNull { it.toDoubleOrNull() }.filter { it in 0.0..20.0 }
                        val notasLab=lab.mapNotNull { it.toDoubleOrNull() }.filter { it in 0.0..20.0 }

                        if(notasExamen.size==4 && notasLab.size==8 && nombreAlumno.isNotBlank()){
                            val alumno=Alumno(nombreAlumno,notasExamen,notasLab)
                            alumnosCalculado=alumno
                            mostrarResultado=true
                        }
                    }) {
                        Text("Calcular")
                    }
                }
            }
        }

        if(mostrarResultado && alumnosCalculado !=null){
            Spacer(Modifier.height(17.dp))
            Text("Resultado del alumno", style = MaterialTheme.typography.titleLarge )
            Text("Alumno: ${alumnosCalculado!!.nombre}")
            Text("Promedio Examanes: ${"%.2f".format(alumnosCalculado!!.examanes.sortedDescending().take(3).average())}")
            Text("Promedio Laboratorios: ${"%.2f".format(alumnosCalculado!!.laboratorio.average())}")
            Text("Promedio Final: ${"%.2f".format(alumnosCalculado!!.calcularPromedio())}")
            Text(
                "Estado: "+when{
                    resultadoSusti!=null -> resultadoSusti!!.second
                    else -> alumnosCalculado!!.estadoFinal()
                }
            )

            if (alumnosCalculado!!.estadoFinal()=="SUSTI" && !mostrarResultadosSusti){
                Spacer(Modifier.height(12.dp))
                Button(onClick = {
                    mostrarResultadosSusti=true
                }) {
                    Text("Ir a Susti")
                }
            }
        }

        if (mostrarResultadosSusti && alumnosCalculado!!.estadoFinal()=="SUSTI"){
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(
                value = notaSusti,
                onValueChange = {notaSusti=it},
                label = {Text("Nota de Sustitutorio")},
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            Button(onClick = {
                val notaDouble = notaSusti.toDoubleOrNull()
                if(notaDouble!=null){
                    resultadoSusti=alumnosCalculado!!.calcularConSusti(notaDouble)
                }
            }) {
                Text("Calcular Sustitutorio")
            }
        }

        if(resultadoSusti!=null){
            Spacer(Modifier.height(20.dp))
            Text("Resultado con sustitutorio", style = MaterialTheme.typography.titleLarge)
            Text("Nuevo promedio Final: ${"%.2f".format(resultadoSusti!!.first)}")
            Text("Nuevo Estado: ${resultadoSusti!!.second}")

        }
    }
}

data class Alumno(
    val nombre: String,
    val examanes: List<Double>,
    val laboratorio: List<Double>
){
    fun calcularPromedio(): Double{
        val mejoresExamanes=examanes.sortedDescending().take(3)
        val promedioExamenes=
            if(mejoresExamanes.isNotEmpty()) mejoresExamanes.average() else 0.0
        val promedioLabs= if(laboratorio.isNotEmpty()) laboratorio.average() else 0.0
        return (promedioExamenes * 0.30) + (promedioLabs * 0.70)
    }

    fun estadoFinal(): String{
        val prom=calcularPromedio()
        return when{
            prom >=10.5 -> "APROBADO"
            prom >=8.0->"SUSTI"
            else ->"DESAPROBADO"
        }
    }

    fun calcularConSusti(notaSusti: Double): Pair<Double,String>{
        val mejoresExamanes=examanes.sortedDescending().take(3).toMutableList()
        val peorExamen=mejoresExamanes.minOrNull()?:0.0
        if(notaSusti>peorExamen){
            mejoresExamanes[mejoresExamanes.indexOf(peorExamen)]=notaSusti
        }
        val promedioExamen=mejoresExamanes.average()
        val promedioLabs=laboratorio.average()
        val nuevoPromedio=(promedioExamen*0.30)+(promedioLabs*0.70)
        val nuevoEstado=if(nuevoPromedio>=10.5)"APROBADO" else "DESAPROBADO"
        return nuevoPromedio to nuevoEstado
    }
}