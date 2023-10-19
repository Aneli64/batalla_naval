import org.w3c.dom.Document
import java.io.File
import javax.xml.parsers.DocumentBuilderFactory
import javax.xml.transform.Transformer
import javax.xml.transform.TransformerFactory
import javax.xml.transform.dom.DOMSource
import javax.xml.transform.stream.StreamResult

fun main() {

    val xml = File("batalla_navalPRUEBA.xml")
    val instancia = DocumentBuilderFactory.newInstance()
    val constr = instancia.newDocumentBuilder()
    val doc = constr.parse(xml)

    fun guardarDocumentoXML(doc: Document, nombreArchivo: String) {
        val transformerFactory = TransformerFactory.newInstance()
        val transformer: Transformer = transformerFactory.newTransformer()
        transformer.setOutputProperty("indent", "yes") // Habilitar la indentación
        transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2") // Espacios de indentación
        val source = DOMSource(doc)
        val result = StreamResult(File(nombreArchivo))
        transformer.transform(source, result)
        println("Archivo XML guardado como $nombreArchivo")
    }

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
    //val listaBarcos = mutableListOf(portaviones, buque, submarino, crucero, lancha)

    val tablero = Tablero()
    tablero.guardarPartida(portaviones, doc)
    tablero.guardarPartida(buque, doc)
    tablero.guardarPartida(submarino, doc)
    tablero.guardarPartida(crucero, doc)
    tablero.guardarPartida(lancha, doc)

    //Pasar objetos barco al XML (probando aqui para que luego lo haga la clase Tablero correctamente)
    val root = doc.documentElement
    val elementos = root.getElementsByTagName("barcos")

    //lista de barcos salida del metodo de la clase tablero
    val listaBarcos = mutableListOf<Barco>()

    for (i in 0..<elementos.length) {
        for (j in 0..<elementos.item(i).childNodes.length) {
            //tipoBarco almacena el tipo de barco que se encuentra en el Xml
            val tipoBarco = elementos.item(i).childNodes.item(j).nodeName
            //val coordenadas = elementos.item(i).childNodes.item(j).textContent //la listOf<Pair> debe salir de aqui
            //println(elementos.item(i).childNodes.item(j).textContent) //la listOf<Pair> debe salir de aqui
            when (tipoBarco) {
                "portaviones" -> listaBarcos.add(Portaviones(listOf(Pair(1, 2), Pair(1, 3), Pair(1, 4), Pair(1, 5), Pair(1, 6))))
                "buque" -> listaBarcos.add(Buque(listOf(Pair(1, 2), Pair(1, 3), Pair(1, 4), Pair(1, 5))))
                "submarino" -> listaBarcos.add(Submarino(listOf(Pair(1, 2), Pair(1, 3), Pair(1, 4))))
                "crucero" -> listaBarcos.add(Crucero(listOf(Pair(1, 2), Pair(1, 3))))
                "lancha" -> listaBarcos.add(Lancha(listOf(Pair(1, 2))))
            }
        }
    }

    val coords = tablero.recuperarPartida(doc)
    for (item in coords){
        println(item)
    }

    //no olvidar borrar contenido antes de guardar para eivtar errores de sobrescrito
    guardarDocumentoXML(doc, "batalla_navalPRUEBA.xml")
}