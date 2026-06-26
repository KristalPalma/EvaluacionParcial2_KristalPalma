/**
 * Project: My Application
 * From:
 * Created by: KristalPalma
 * On: 25/06/2026
 * All rights reserved: 2026
 */

val participantes = mutableListOf<String>()
val puntosParticipantes = mutableListOf<MutableList<Int>>()
var totalParticipantes = 0
var participanteMayor= ""
var participanteMenor = ""


fun main (){

    do{
        println(""" BIENVENIDO AL TORNEO DE VIDEOJUEGOS """)
        mostrarMenu()
        val opcion = readlnOrNull()?:""
     when (opcion) {
         "1" -> {println("Registrar participante")
                 registrarParticipante()
                 }
         "2" -> {println("Registrar puntos")
                 registrarPuntos()
                 }
         "3" -> {println("Consultar participante")
                 consultarParticipante()
                }
         "4" -> {println("Mostrar estadísticas del torneo")}
         "5" -> { println("Saliendo del programa...")
             return}
     }



    }while (true)
}

fun mostrarMenu(){
    println(""" MENÚ DE OPCIONES
        
        1. Registrar participante
        2. Registrar puntos 
        3. Consultar participante
        4. Mostrar estadísticas del torneo 
        5. Salir
        
        Seleccione una opción:""".trimIndent())
}

fun registrarParticipante(){
    do {
        println("Ingrese el nombre del participante: ")
        val nombre = readlnOrNull()?.trim()?.lowercase()?: ""

        if (nombre.isBlank()) {
            println("El nombre del participante es obligatorio")
            continue
        }

        if (existeParticipante(nombre)){
            println("El participante ya existe")
            continue
        }

        println("Registrando participante...")
        participantes.add(nombre.lowercase())
        puntosParticipantes.add(mutableListOf())
        totalParticipantes ++
        println("Participante $nombre registrado exitosamente")
        return
    }while (true)
}

fun existeParticipante(nombre: String): Boolean{
    return participantes.contains(nombre)
}

fun registrarPuntos(){
    if (participantes.isEmpty()){
        println("No hay participantes registrados...")
        return
    }

    do {
        println("SELECCIONE UN PARTICIPANTE DE LA LISTA")
        println("Lista de participantes registrados $participantes")
        println("Ingrese el nombre del participante: ")
        val nombre = readlnOrNull()?.trim()?.lowercase()?:""
        if (nombre.isBlank()) {
            println("El nombre del participante es obligatorio")
            continue
        }

        if (!existeParticipante(nombre)) {
            println("Validde el nombre del participante en la lista")
            continue
        }

        if (existeParticipante(nombre)){
            println("REGISTREMOS PUNTOS DEL PARTICIPANTE $nombre")

            do {
                println("Ingrese los puntos del participante: ")
                val puntos = readlnOrNull()?.trim()?.toIntOrNull()?: -1

                if (puntos <= 0){
                println("Puntos inválidos")
                continue
                }

                println("Registrando puntos...")
                val participanteIndex = participantes.indexOf(nombre)
                puntosParticipantes[participanteIndex].add(puntos)
                println("Puntos registrados exitosamente")
                return
            }while (true)
        }
    }while (true)
}

fun consultarParticipante(){
    if (participantes.isEmpty()){
        println("No hay participantes registrados...")
        return
    }

    do {
        println("Lista de participantes registrados $participantes")
        println("Ingrese el nombre del participante: ")
        val nombreparticipante = readlnOrNull()?.trim()?.lowercase() ?: ""

        if (nombreparticipante.isEmpty()) {
            println("El nombre del participante es obligatorio")
            continue
        }

        if (!existeParticipante(nombreparticipante)) {
            println("Valide el nombre del participante en la lista")
            continue
        }

        println("INFORMACIÓN DEL PARTICIPANTE $nombreparticipante")
        val participanteIndex = participantes.indexOf(nombreparticipante)
        val puntosParticipante = puntosParticipantes[participanteIndex]

        if (puntosParticipante.isEmpty()){
            println("No hay puntos registrados para $nombreparticipante")
            return
        }
        println("puntos registrados $puntosParticipante")

        val totalPuntos = puntosParticipante.sum()
        println("total de puntos $totalPuntos")
        val promedioPuntos = totalPuntos / puntosParticipante.size
        println("promedio de puntos $promedioPuntos")
        val categoria = obtenerCategoria(totalPuntos)
        println("Categoría: $categoria")
        return

    }while (true)
}

fun obtenerCategoria(totalPuntos: Int ): String{
    var categoria = ""

    categoria = if (totalPuntos >= 1000){
        "Leyenda"
    }
    else if (totalPuntos >= 500){
        "Experto"
    }
    else if (totalPuntos >= 200){
        "Competidor"
    }
    else {
        "Novato"
    }
    return categoria
}
