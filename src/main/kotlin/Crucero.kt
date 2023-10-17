// Subclase Crucero
class Crucero(var coordenadas: List<Pair<Int, Int>> = listOf()) : Barco() {
    var localizacion: MutableList<Pair<Int, Int>> = mutableListOf()

    init {
        if (coordenadas.size == 2) {
            localizacion.addAll(coordenadas)
        } else {
            throw IllegalArgumentException("El Crucero debe tener 2 coordenadas.")
        }
    }

    override fun toString(): String {
        return "Crucero(coordenadas=$coordenadas)"
    }
}