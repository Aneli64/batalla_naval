// Subclase Portaviones
class Portaviones(var coordenadas: List<Pair<Int, Int>> = listOf()) : Barco() {
    var localizacion: MutableList<Pair<Int, Int>> = mutableListOf()

    init {
        if (coordenadas.size == 5) {
            localizacion.addAll(coordenadas)
        } else {
            throw IllegalArgumentException("El Portaviones debe tener 5 coordenadas.")
        }
    }

    override fun toString(): String {
        return "Portaviones(coordenadas=$coordenadas)"
    }
}