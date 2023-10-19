import org.w3c.dom.Document
import org.w3c.dom.Element
import org.w3c.dom.NodeList
import java.io.File
import java.io.PipedInputStream

class Tablero {
    var size_letra = 10
    var size_num = 10

    //Pasar objetos barco al XML
    fun guardarPartida(barco: Barco, doc: Document) {
        val root = doc.documentElement
        val elementos = root.getElementsByTagName("barcos")
        var etiquetaBarco: Element? = null
        var coordenada: List<Pair<Int, Int>> = listOf() //coordenadas que tendra nuestro barco

        when (barco) {
            is Portaviones -> {
                etiquetaBarco = doc.createElement("portaviones")
                coordenada = barco.coordenadas
            }

            is Crucero -> {
                etiquetaBarco = doc.createElement("crucero")
                coordenada = barco.coordenadas
            }

            is Buque -> {
                etiquetaBarco = doc.createElement("buque")
                coordenada = barco.coordenadas
            }

            is Lancha -> {
                etiquetaBarco = doc.createElement("lancha")
                coordenada = barco.coordenadas
            }

            is Submarino -> {
                etiquetaBarco = doc.createElement("submarino")
                coordenada = barco.coordenadas
            }
        }

        for (i in 0..<elementos.length) {
            elementos.item(i).appendChild(etiquetaBarco)
            val coord = doc.createElement("coordenada")
            coord.textContent = "$coordenada"
            etiquetaBarco?.appendChild(coord)
        }
    }

    //Pasar nodos de nuestro XML a objetos
    fun recuperarPartida(doc: Document): MutableList<String> {
        var listaBarcos = mutableListOf<Barco>()
        val root = doc.documentElement
        val elementos = root.getElementsByTagName("barcos")
        val coordenadas = mutableListOf<String>()



        for (i in 0..<elementos.length) {
            for (j in 0..<elementos.item(i).childNodes.length) {
                //tipoBarco almacena el tipo de barco que se encuentra en el Xml
                //val tipoBarco = elementos.item(i).childNodes.item(j).nodeName
                coordenadas.add(elementos.item(i).childNodes.item(j).textContent)//la listOf<Pair> debe salir de aqui
                /*when (tipoBarco) {
                    "portaviones" -> listaBarcos.add(Portaviones(listOf(Pair(1, 2), Pair(1, 3), Pair(1, 4), Pair(1, 5), Pair(1, 6)))) //PAIR[0][1]??? con uso de split
                    "buque" -> listaBarcos.add(Buque(listOf(Pair(1, 2), Pair(1, 3), Pair(1, 4), Pair(1, 5))))
                    "submarino" -> listaBarcos.add(Submarino(listOf(Pair(1, 2), Pair(1, 3), Pair(1, 4))))
                    "crucero" -> listaBarcos.add(Crucero(listOf(Pair(1, 2), Pair(1, 3))))
                    "lancha" -> listaBarcos.add(Lancha(listOf(Pair(1, 2))))
                }*/
            }
        }

        val pairRegex = "\\((\\d+), (\\d+)\\)".toRegex() //expresion regular que utilizaremos para convertir cada uno en Pair<Int, Int>
        val matchResults = pairRegex.findAll(coordenadas.toString())
        val coordenadasSALIDA:MutableList<String> = mutableListOf()

        for (item in matchResults){ //pasamos coordenadas a lista usando la expresion regular
            val coord1 = item.groupValues[1]
            val coord2 = item.groupValues[2]

            coordenadasSALIDA.add("$coord1, $coord2")
        }

        return coordenadasSALIDA
    }

    fun dibujaTablero(): String {
        return ""
    }
}
