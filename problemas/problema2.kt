/* Una bateria comienza con \(0\%\) de carga. un cargador anade 15% cad minuto. se debe detener el ciclo cuanado llegue a 100*/

fun main() {
    var carga = 0
    var minuto = 0

    while (carga < 100) {
        carga += 15
        minuto++

        if (carga > 100) {
            carga = 100
        }

        println("Minuto $minuto: $carga%")
    }

    println("Carga completa")
}