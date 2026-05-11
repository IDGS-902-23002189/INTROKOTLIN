/*Un controlador PLC bloquea el acceso tras 3 intentos fallidos de ingresar una clave de seguridad*/

fun main() {
    val claveCorrecta = "1234"
    var intentosFallidos = 0

    while (intentosFallidos < 3) {
        print("Ingresa la clave: ")
        val clave = readLine() ?: ""

        if (clave == claveCorrecta) {
            println("Acceso permitido")
            return
        } else {
            intentosFallidos++
            println("Clave incorrecta. Intento $intentosFallidos de 3")
        }
    }

    println("Acceso bloqueado")
}