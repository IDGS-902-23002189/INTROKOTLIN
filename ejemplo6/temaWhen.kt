
fun main(parametro: Array<String>){
    println("Ingrese coordenada x del punto:")
    val x= readln().toInt()
    println("Ingrese coordenada y del punto:")
    val y=readln().toInt()
    when{
        x > 0 && y > 0 ->("Primer cuadrante")
        x < 0 && y > 0 ->("Segundo cuadrante")
        x < 0 && y < 0 ->("Tercer cuadrante")
        x > 0 && y < 0 ->("Cuarto cuadrante")
        
        else -> println("El punto se encuentra en un eje")
    }
}