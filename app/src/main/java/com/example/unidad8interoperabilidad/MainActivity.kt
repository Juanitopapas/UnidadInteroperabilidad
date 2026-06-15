package com.example.unidad8interoperabilidad

import android.os.Bundle
import android.view.LayoutInflater
import android.widget.CalendarView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import java.util.Calendar

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    PantallaInteroperabilidad()
                }
            }
        }
    }
}

@Composable
fun PantallaInteroperabilidad() {
    var fechaSeleccionada by remember {
        mutableStateOf("Selecciona una fecha en el calendario")
    }

    var iniciarSemanaEnLunes by remember {
        mutableStateOf(true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text(
            text = "Unidad 8: Vistas y Compose",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Ejemplo de interoperabilidad usando AndroidView con CalendarView tradicional.",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        AndroidView(
            modifier = Modifier.fillMaxWidth(),
            factory = { context ->
                val view = LayoutInflater.from(context)
                    .inflate(R.layout.calendar_view_layout, null, false)

                val calendarView = view.findViewById<CalendarView>(R.id.calendarView)

                calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
                    fechaSeleccionada =
                        "Fecha seleccionada: $dayOfMonth/${month + 1}/$year"
                }

                view
            },
            update = { view ->
                val calendarView = view.findViewById<CalendarView>(R.id.calendarView)

                calendarView.firstDayOfWeek =
                    if (iniciarSemanaEnLunes) Calendar.MONDAY else Calendar.SUNDAY
            }
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = fechaSeleccionada,
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                iniciarSemanaEnLunes = !iniciarSemanaEnLunes
            }
        ) {
            Text(
                text = if (iniciarSemanaEnLunes) {
                    "Cambiar inicio de semana a domingo"
                } else {
                    "Cambiar inicio de semana a lunes"
                }
            )
        }
    }
}