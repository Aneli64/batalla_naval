import java.io.File
import javax.xml.parsers.DocumentBuilderFactory

fun main() {

    val xml = File("batalla_navalPRUEBA.xml")
    val instancia = DocumentBuilderFactory.newInstance()
    val constr = instancia.newDocumentBuilder()
    val doc = constr.parse(xml)
    val root = doc.documentElement
    //val elementos = root.getElementsByTagName("batalla_naval")

    val coordenadasPortaviones = listOf(
        Pair(1, 2),
        Pair(1, 3),
        Pair(1, 4),
        Pair(1, 5),
        Pair(1, 6)
    )
    val coordenadasBuque = listOf(Pair(1, 2), Pair(1, 3), Pair(1, 4), Pair(1, 5))
    val coordenadasSubmarino = listOf(Pair(1, 2), Pair(1, 3), Pair(1, 4))
    val coordenadasCrucero = listOf(Pair(1, 2), Pair(1, 3))
    val coordenadasLancha = listOf(Pair(1, 2))

    val portaviones = Portaviones(coordenadasPortaviones)
    val buque = Buque(coordenadasBuque)
    val submarino = Submarino(coordenadasSubmarino)
    val crucero = Crucero(coordenadasCrucero)
    val lancha = Lancha(coordenadasLancha)

    val elementos = root.getElementsByTagName("barcos")

    /*for(i in 0..<elementos.length){
        for (j in 0..<elementos.item(i).childNodes.length){
            println(elementos.item(i).childNodes.item(j).textContent)
        }
    }*/

    for(i in 0..<elementos.length){ //crear nuevo xml seria mejor igual
        val etiquetaBarco = doc.createElement("Submarino")
        elementos.item(i).appendChild(etiquetaBarco)
    }


}