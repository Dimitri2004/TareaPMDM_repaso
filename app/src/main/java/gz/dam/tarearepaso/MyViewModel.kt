package gz.dam.tarearepaso


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

class MyViewModel : ViewModel() {

    private val estadoFlow = MutableStateFlow(Estado.INICIO)
    val estadosFlow: StateFlow<Estado> = estadoFlow.asStateFlow()

    private val progresoFlow = MutableStateFlow(0)
    val progresosFlow: StateFlow<Int> = progresoFlow.asStateFlow()

    private val resultadoFlow = MutableStateFlow("")
    val resultadosFlow: StateFlow<String> = resultadoFlow.asStateFlow()

    fun iniciarLectura() {
        viewModelScope.launch {
            estadoFlow.value = Estado.CARGANDO

            val tamanioArchivo = Random.nextInt(50, 151) // tamaño simulado entre 50 y 150
            val incremento = 10
            val pasos = 100 / incremento

            for (i in 1..pasos) {
                // Simula tiempo según el tamaño del archivo
                val delayTiempo = (tamanioArchivo / pasos).toLong() * 10
                delay(delayTiempo)

                progresoFlow.value = i * incremento
            }

            estadoFlow.value = Estado.FINALIZADO
            resultadoFlow.value = "Archivo de $tamanioArchivo MB leído con éxito"
        }
    }
}
