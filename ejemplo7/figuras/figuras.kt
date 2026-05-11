/*Crear un programa que permita calcular el área de 4 figuras, mostrara un menú para elegir 
la figura a calcular el área, pedirá los valores necesarios y mostrara el resultado,
 a continuación, mostrara nuevamente el menú termina al elegir opción 5*/

/*
fun main() {
    var opcion: Int

    do {
        println("\n--- MENU ---")
        println("1. Area de un cuadrado")
        println("2. Area de un rectangulo")
        println("3. Area de un triangulo")
        println("4. Area de un rombo")
        println("5. Salir")
        print("Ingrese el numero de la opcion que desea: ")

        opcion = readln().toInt()

        if (opcion == 1) {
            println("1. Area de un cuadrado")
            println("Ingrese el lado: ")
            val lado = readln().toDouble()
            val area = lado * lado
            println("El area del cuadrado: $area")
        }

        if (opcion == 2) {
            println("2. Area de un rectangulo")
            print("Ingrese la base: ")
            val base = readln().toDouble()
            print("Ingrese la altura: ")
            val altura = readln().toDouble()
            val area = base * altura
            println("El area del rectangulo es: $area")
        }

        if (opcion == 3) {
            println("3. Area de un triangulo")
            print("Ingrese la base: ")
            val base = readln().toDouble()
            print("Ingrese la altura: ")
            val altura = readln().toDouble()
            val area = (base * altura) / 2
            println("El area del triangulo es: $area")
        }

        if (opcion == 4) {
            println("4. Area de un rombo")
            print("Ingrese la diagonal mayor: ")
            val dMayor = readln().toDouble()
            print("Ingrese la diagonal menor: ")
            val dMenor = readln().toDouble()
            val area = (dMayor * dMenor) / 2
            println("El area del rombo es: $area")
        }

        if (opcion < 1 || opcion > 5) {
            println("Opcion no valida")
        }

    } while (opcion != 5)

    println("Operacion terminada")
}
*/

fun areaCuadrado() {
    println("1. Area de un cuadrado")
    print("Ingrese el lado: ")
    val lado = readln().toDouble()
    val area = lado * lado
    println("El area del cuadrado es: $area")
}

fun areaRectangulo() {
    println("2. Area de un rectangulo")
    print("Ingrese la base: ")
    val base = readln().toDouble()
    print("Ingrese la altura: ")
    val altura = readln().toDouble()
    val area = base * altura
    println("El area del rectangulo es: $area")
}

fun areaTriangulo() {
    println("3. Area de un triangulo")
    print("Ingrese la base: ")
    val base = readln().toDouble()
    print("Ingrese la altura: ")
    val altura = readln().toDouble()
    val area = (base * altura) / 2
    println("El area del triangulo es: $area")
}

fun areaRombo() {
    println("4. Area de un rombo")
    print("Ingrese la diagonal mayor: ")
    val dMayor = readln().toDouble()
    print("Ingrese la diagonal menor: ")
    val dMenor = readln().toDouble()
    val area = (dMayor * dMenor) / 2
    println("El area del rombo es: $area")
}

fun main() {
    var opcion: Int

    do {
        println("\n--- MENU ---")
        println("1. Area de un cuadrado")
        println("2. Area de un rectangulo")
        println("3. Area de un triangulo")
        println("4. Area de un rombo")
        println("5. Salir")
        print("Ingrese el numero de la opcion que desea: ")

        opcion = readln().toInt()

        if (opcion == 1) {
            areaCuadrado()
        }

        if (opcion == 2) {
            areaRectangulo()
        }

        if (opcion == 3) {
            areaTriangulo()
        }

        if (opcion == 4) {
            areaRombo()
        }

        if (opcion < 1 || opcion > 5) {
            println("Opcion no valida")
        }

    } while (opcion != 5)

    println("Operacion terminada")
}