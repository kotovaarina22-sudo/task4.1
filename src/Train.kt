class Train(val route: String) {
    private val wagons = mutableListOf<Wagon>()

    fun addWagon(wagon: Wagon) {
        wagons.add(wagon)
    }

    fun fillWagons(totalPassengers: Int) {
        var remaining = totalPassengers
        while (remaining > 0) {
            val capacity = kotlin.random.Random.nextInt(5, 26) // [5, 25]
            val wagon = Wagon(capacity)
            remaining = wagon.addPassengers(remaining)
            addWagon(wagon)
        }
    }

    fun printWagonsInfo() {
        wagons.forEachIndexed { index, wagon ->
            println("Вагон ${index + 1}: вместимость=${wagon.capacity}, пассажиров=${wagon.passengers}")
        }
    }

    val wagonCount: Int
        get() = wagons.size
}