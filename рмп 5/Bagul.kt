fun main() {

try {
    println("Введите число от 0 до 9")
    var a: Int = readLine()!!.toInt()

    when(a) {
        0 -> println("ноль")
        1 -> println("один")
        2 -> println("два")
        3 -> println("три")
        4 -> println("четыре")
        5 -> println("пять")
        6 -> println("шесть")
        7 -> println("семь")
        8 -> println("восемь")
        9 -> println("девять")
    }
}
catch (e:NumberFormatException) {
    println("неверный формат")
}

}