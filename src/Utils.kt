val CITIES = listOf(
    "Москва", "Санкт-Петербург", "Новосибирск", "Екатеринбург", "Казань",
    "Нижний Новгород", "Челябинск", "Самара", "Омск", "Ростов-на-Дону",
    "Уфа", "Красноярск", "Воронеж", "Пермь", "Волгоград", "Краснодар",
    "Саратов", "Тюмень", "Тольятти", "Ижевск"
)

fun createRoute(): String {
    var city1: String
    var city2: String
    do {
        city1 = CITIES.random()
        city2 = CITIES.random()
    } while (city1 == city2)
    return "$city1 — $city2"
}

fun sellTickets(): Int {
    return kotlin.random.Random.nextInt(5, 202) // [5, 201]
}

fun getUserChoice(): String {
    while (true) {
        print("Введите 'EXIT' для завершения или 'GO' для составления поезда: ")
        val input = readLine()?.trim()?.uppercase() ?: ""
        if (input == "EXIT" || input == "GO") {
            return input
        }
        println("Некорректный ввод. Пожалуйста, введите 'EXIT' или 'GO'.")
    }
}