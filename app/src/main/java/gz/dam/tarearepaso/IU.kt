package gz.dam.tarearepaso

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LectorArchivosUI(viewModel: MyViewModel) {

    val estado by viewModel.estadosFlow.collectAsState()
    val progreso by viewModel.progresosFlow.collectAsState()
    val resultado by viewModel.resultadosFlow.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Estado: $estado")
        Spacer(modifier = Modifier.height(16.dp))

        LinearProgressIndicator(
            progress = progreso / 100f,
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text("$progreso%")

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { viewModel.iniciarLectura() }) {
            Text("Iniciar Descarga")
        }

        Spacer(modifier = Modifier.height(16.dp))
        if (estado == Estado.FINALIZADO) {
            Text("Resultado: $resultado")
        }
    }
}
