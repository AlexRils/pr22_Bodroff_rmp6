import java.lang.NumberFormatException

fun main() {

    try{
        println("введите первое число")
        var a: Double = readLine()!!.toDouble()
        println("введите второе число")
        var b: Double = readLine()!!.toDouble()


        if (a==b) {
            a=Math.pow(a, 3.0)
            println("{$a} {$b}")
        }
        else {
            if (a>b) {
                a=a+1
                println("{$a} {$b}")
            }
            else {
                if (a<b) {
                    b=b+1
                    println("{$a} {$b}")
                }
                else {
                    println("введено не правильно")
                }
            }
        }
    }
    catch (e:NumberFormatException) {
        println("неверный формат")
    }

}