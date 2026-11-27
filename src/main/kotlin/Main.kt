// Задача 1: "Только что"

fun minutesText(minutes: Long): String = when {
    minutes % 10 == 1L && minutes % 100 != 11L -> "$minutes минуту"
    minutes % 10 in 2..4 && minutes % 100 !in 12..14 -> "$minutes минуты"
    else -> "$minutes минут"
}

fun hoursText(hours: Long): String = when {
    hours % 10 == 1L && hours % 100 != 11L -> "$hours час"
    hours % 10 in 2..4 && hours % 100 !in 12..14 -> "$hours часа"
    else -> "$hours часов"
}

fun agoToText(seconds: Long): String = when (seconds) {
    in 0..60 -> "был(а) только что"
    in 61..60 * 60 -> "был(а) в сети ${minutesText(seconds / 60)} назад"
    in 60 * 60 + 1..24 * 60 * 60 -> "был(а) в сети ${hoursText(seconds / 60 / 60)} назад"
    in 24 * 60 * 60 + 1..48 * 60 * 60 -> "был(а) вчера"
    in 48 * 60 * 60 + 1..72 * 60 * 60 -> "был(а) позавчера"
    else -> "был(а) давно"
}

// Задача 2: "Разная комиссия"

const val FREE_LIMIT = 75_000L

fun calculateCommission(
    cardType: String = "VK Pay",
    previousTransfers: Long = 0,
    transferAmount: Long
): Long = when (cardType) {
    "VK Pay" -> 0L
    "MasterCard", "Maestro" -> {
        if (previousTransfers + transferAmount <= FREE_LIMIT) 0L
        else ((transferAmount * 0.006) + 20).toLong()
    }
    "Visa", "Мир" -> {
        val commission = transferAmount * 0.0075
        if (commission < 35) 35L else commission.toLong()
    }
    else -> 0L
}

// Ввод данных

fun readLong(prompt: String): Long {
    while (true) {
        print(prompt)
        val value = readln().trim().toLongOrNull()
        if (value != null) return value
        println("Ошибка: введите целое число, например 5000")
    }
}

fun readCardType(): String {
    while (true) {
        println("Выберите тип карты/счёта:")
        println("1 - VK Pay")
        println("2 - MasterCard")
        println("3 - Maestro")
        println("4 - Visa")
        println("5 - Мир")
        print("Ваш выбор: ")
        when (readln().trim()) {
            "1" -> return "VK Pay"
            "2" -> return "MasterCard"
            "3" -> return "Maestro"
            "4" -> return "Visa"
            "5" -> return "Мир"
            else -> println("Ошибка: введите число от 1 до 5")
        }
    }
}

// Вывод

fun runTask1() {
    println("Задача 1: Когда был(а) в сети")
    val seconds = readLong("Сколько секунд назад был(а) в сети пользователь: ")
    println("Пользователь ${agoToText(seconds)}\n")
}

fun runTask2() {
    println("Задача 2: Разная комиссия")
    val cardType = readCardType()
    val previousTransfers = readLong("Введите сумму предыдущих переводов за месяц (руб.): ")
    val transferAmount = readLong("Введите сумму перевода (руб.): ")
    val commission = calculateCommission(cardType, previousTransfers, transferAmount)
    println("Комиссия за перевод $transferAmount руб. ($cardType): $commission руб.")
}

fun main() {
    runTask1()
    runTask2()
}