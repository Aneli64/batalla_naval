// Subclase Submarino
class Submarino(var coordenadas: List<Pair<Int, Int>> = listOf()) : Barco() {
    var localizacion: MutableList<Pair<Int, Int>> = mutableListOf()

    init {
        if (coordenadas.size == 3) {
            localizacion.addAll(coordenadas)
        } else {
            throw IllegalArgumentException("El Submarino debe tener 3 coordenadas.")
        }
    }

    override fun toString(): String {
        return "Submarino(coordenadas=$coordenadas)"
    }
}