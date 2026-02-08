fun main() {

    try {
        println("введите x")
        var x: Double = readLine()!!.toDouble()
        var rez: Double
        if (x<= -3) {
            var x=9
            println(x)

        }
        else {
            if (x > -3) {
                rez = Math.pow(x, 2.0)
                x = 1/rez+1
                println(x)
            }
        }
    }
    catch (e: NumberFormatException) {
        println("неверный формат данных")
    }
}