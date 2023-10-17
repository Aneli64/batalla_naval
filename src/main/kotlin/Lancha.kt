// Subclase Lancha
class Lancha(var coordenadas: List<Pair<Int, Int>> = listOf()) : Barco() {
    var localizacion: MutableList<Pair<Int, Int>> = mutableListOf()

    init {
        if (coordenadas.size == 1) {
            localizacion.addAll(coordenadas)
        } else {
            throw IllegalArgumentException("La Lancha debe tener 1 coordenadas.")
        }
    }

    override fun toString(): String {
        return "Lancha(coordenadas=$coordenadas)"
    }
}