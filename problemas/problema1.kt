/*Programa que solicita al usuario ingresar el diametro de una tuberia.
No se permiten valores negativos o 0. El programa debe pedir el dato repetidaente hata que el user ingrese
un valor valido
*/
fun main() {
    var valor: Double

    do {
        print("Ingrese un valor mayor a 0: ")
        valor = readln().toDouble()

        if (valor <= 0.0) {
            println("Valor inválido: $valor")
        }

    } while (valor <= 0.0)

    println("Valor válido: $valor")
}