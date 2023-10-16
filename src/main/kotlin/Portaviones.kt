// Subclase Portaviones
class Portaviones(coordenadas: List<Pair<Int, Int>>) : Barco() {
    var localizacion: MutableList<Pair<Int, Int>> = mutableListOf()

    init {
        if (coordenadas.size == 5) {
            localizacion.addAll(coordenadas)
        } else {
            throw IllegalArgumentException("El Portaviones debe tener 5 coordenadas.")
        }
    }
}