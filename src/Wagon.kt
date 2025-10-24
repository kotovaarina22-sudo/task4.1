class Wagon(val capacity: Int) {
    var passengers: Int = 0
        private set

    fun addPassengers(count: Int): Int {
        val available = capacity - passengers
        return if (count <= available) {
            passengers += count
            0
        } else {
            passengers = capacity
            count - available
        }
    }

    override fun toString(): String {
        return "Вагон(вместимость=$capacity, пассажиров=$passengers)"
    }
}