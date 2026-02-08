fun main() {

    try {
        println("Введите ВОЗРАСТ")
        var a: Int = readLine()!!.toInt()

        when(a) {
          in 0..2 -> println("младенец")
           in 3..12 -> println("ребенок")
            in 13..20 -> println("подросток")
            in 21..45 -> println("молодой человек")
           in 46..60 -> println("зрелость")
            in 61..100 -> println("старость")
        }
    }
    catch (e:NumberFormatException) {
        println("неверный формат")
    }

}





