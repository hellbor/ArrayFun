
fun main() {
    val num = intArrayOf(3,5,7,9,11)
    val result = sumArray(num)
    println("Сумма Элементов массива: $result")


    val array = intArrayOf(2,4,7,9,11)
    println("Max number = ${maxOfNumbers(3,7,9,5)}")
    println("Max number = ${maxOfNumbers(11,5,17)}")
    println("Max number = ${maxOfNumbers(-2,-7,2)}")
    println("Max number = ${maxOfNumbers()}")
}

fun sumArray(numbers: IntArray): Int {
    var sum = 0
    for (i in 0 until numbers.size) {
        sum += numbers[i]
    }
    return sum
}

fun maxOfNumbers(vararg numbers: Int): Int {
    if(numbers.isEmpty())
        return 0
    var max = numbers[0]
    for (i in 1 until numbers.size) {
        if (numbers[i] > max) {
            max = numbers[i]
        }
    }
    return max
}
