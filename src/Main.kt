fun main() {
    println("Добро пожаловать в систему планирования поездов!")

    while (true) {
        val choice = getUserChoice()
        if (choice == "EXIT") {
            println("Работа завершена. До свидания!")
            break
        }

        val route = createRoute()
        println("Направление создано: $route")

        val passengers = sellTickets()
        println("Продано билетов: $passengers")

        val train = Train(route)
        train.fillWagons(passengers)
        println("Поезд сформирован. Количество вагонов: ${train.wagonCount}")

        println("Поезд $route, состоящий из ${train.wagonCount} вагонов, отправлен!")
        println("Информация по вагонам:")
        train.printWagonsInfo()
        println()
    }
}