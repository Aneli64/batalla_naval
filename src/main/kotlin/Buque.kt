// Subclase Buque
class Buque(var coordenadas: List<Pair<Int, Int>> = listOf()) : Barco() {
    var localizacion: MutableList<Pair<Int, Int>> = mutableListOf()

    init {
        if (coordenadas.size == 4) {
            localizacion.addAll(coordenadas)
        } else {
            throw IllegalArgumentException("El Buque debe tener 4 coordenadas.")
        }
    }

    override fun toString(): String {
        return "Buque(coordenadas=$coordenadas)"
    }
}