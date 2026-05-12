/*Suma de dos matrices 3x3 en kotlin
Crear programa que permita al usaurio ingresar por teclado los alores de dos matricesde tamano de 3x3 y
 posteriormente realiza la suma de ambas matrices mostrando el resultado en pantalla

 se crean tres matrices 
 matriz1 para almacenar la primera matriz
 matriz2 para lamcenar la seguna atriz
 matriz3 resultao para guardar la suma
 */

 
fun llenarMatriz(matriz: Array<IntArray>, nombre: String) {

    println("Ingrese los valores de la $nombre")

    for (i in 0..2) {
        for (j in 0..2) {
            print("Posicion [$i][$j]: ")
            matriz[i][j] = readln().toInt()
        }
    }
}

fun sumarMatrices(
    matriz1: Array<IntArray>,
    matriz2: Array<IntArray>,
    matriz3: Array<IntArray>
) {

    for (i in 0..2) {
        for (j in 0..2) {
            matriz3[i][j] = matriz1[i][j] + matriz2[i][j]
        }
    }
}

fun mostrarMatriz(matriz: Array<IntArray>) {

    println("\nResultado de la suma de matrices")

    for (i in 0..2) {
        for (j in 0..2) {
            print("${matriz[i][j]}\t")
        }
        println()
    }
}

fun main() {

    val matriz1 = Array(3) { IntArray(3) }
    val matriz2 = Array(3) { IntArray(3) }
    val matriz3 = Array(3) { IntArray(3) }

    llenarMatriz(matriz1, "primera matriz")
    llenarMatriz(matriz2, "segunda matriz")

    sumarMatrices(matriz1, matriz2, matriz3)

    mostrarMatriz(matriz3)
}