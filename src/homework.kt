import java.util.Scanner
import kotlin.math.pow
import kotlin.math.sqrt


fun main() {
    val input = Scanner(System.`in`)

//    val uzs = readln().toDouble()
//    val usd = uzs / 11993
//    val rubl = uzs / 152.63
//    val tenge = uzs / 22.99
//    val euro = uzs / 13841
//    println(usd)
//    println(rubl)
//    println(tenge)
//    println(euro)

//    val n = readln().toInt()
//
//    var k = 1
//    var ans = 1
//    while ((k + 1) * (k + 1) <= n) {
//        ans++
//        k++
//    }
//    println(ans)
//
//    println(sqrt(n.toDouble()).toInt())

//    println("Dinay =")
//    val dinay = readln().toDouble()
//    val mohito = 2*dinay
//    val kola = mohito/1.5
//    val summ = 3*dinay+5*mohito+10*kola
//    println(summ)

//    var n = readln().toInt()
//    while (n >= 1) {
//        println("$n ")
//        n--
//    }

//    println("D =")
//    val d = readln().toInt()
//    println("M =")
//    var m = readln().toInt()
//    val date = when (m) {
//        1, 3, 5, 7, 8, 10, 12 -> {
//            if (d <= 31 && d != 1) d - 1
//            else if (d == 1) {
//                m--
//                when (m) {
//                    2 -> 28
//                    4, 6, 9, 11 -> 30
//                    else -> 31
//                }
//            }
//            else  0
//        }
//        2 -> {
//            if (d <= 28 && d != 1) d - 1
//            else if (d == 1) {
//                m--
//                when (m) {
//                    1, 3, 5, 7, 8, 10, 12 -> 31
//                    4, 6, 9, 11 -> 30
//                    else -> 28
//                }
//            } else 0
//        }
//        4, 6, 9, 11 -> {
//            if (d <= 30 && d != 1) d - 1
//            else if (d == 1) {
//                m--
//                when (m) {
//                    2 -> 28
//                    1, 3, 5, 7, 8, 10, 12 -> 31
//                    else -> 30
//                }
//            } else 0
//        }
//        else -> 0
//    }
//
//    if (date != 0) {
//        when (m) {
//            1 -> println("January $date")
//            2 -> println("February $date")
//            3 -> println("March $date")
//            4 -> println("April $date")
//            5 -> println("May $date")
//            6 -> println("June $date")
//            7 -> println("July $date")
//            8 -> println("Avgust $date")
//            9 -> println("September $date")
//            10 -> println("October $date")
//            11 -> println("November $date")
//            12 -> println("December $date")
//            else -> println("error")
//        }
//    } else {
//        println("error")
//    }

//    homework 50

//    println("A =")
//    val a = readln().toInt()
//    println("B =")
//    val b = readln().toInt()
//    val summ = a + b
//    println(summ)

//    println("N =")
//    val n = readln().toInt()
//    if (n % 2 == 0) {
//        println("Чётное")
//    } else {
//        println("Нечётное")
//    }

//    println("A =")
//    val a = readln().toInt()
//    println("B =")
//    val b = readln().toInt()
//    if (a > b) {
//        println(a)
//    } else {
//        println(b)
//    }

//    println("N =")
//    val n = readln().toInt()
//    if (n > 0) {
//        println("Положительное")
//    } else if (n < 0) {
//        println("Отрицательное")
//    } else {
//        println("0")
//    }

//    println("N =")
//    val n = readln().toInt()
//    for (i in 1 .. 10) {
//        println(n*i)
//    }

//    println("N =")
//    val n = readln().toInt()
//    var summ = 0
//    for (i in 1 .. n) {
//        summ += i
//    }
//    println(summ)

//    println("N =")
//    val n = readln().toInt()
//    var f = 1
//    for (i in 1 .. n) {
//        f *= i
//    }
//    println(f)

//    println("A =")
//    val a = readln().toDouble()
//    println("B =")
//    val b = readln().toDouble()
//    println("N =")
//    val n = readln().toInt()
//    val result = when (n) {
//        1 -> a+b
//        2 -> a-b
//        3 -> a*b
//        4 -> a/b
//        else -> "error"
//    }
//    println(result)

//    println("B =")
//    val b = readln().toInt()
//    if (b > 89 && b < 101) {
//        println("A")
//    } else if (b > 79 && b < 90) {
//        println("B")
//    } else if (b > 69 && b < 80) {
//        println("C")
//    } else if (b > 59 && b < 70) {
//        println("D")
//    } else if (b < 60) {
//        println("F")
//    }

//    println("Year =")
//    val year = readln().toInt()
//    if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
//        println("Високоскый")
//    } else {
//        println("Невисокоскый")
//    }

//    var min = Int.MAX_VALUE
//    for (i in 1 .. 3) {
//        val x = readln().toInt()
//        if (min > x) min = x
//    }
//    println(min)

//    for (i in 1 .. 100) {
//        println(i)
//    }

//    println("N =")
//    val n = readln().toInt()
//    for (i in 1 .. n) {
//        if (i % 2 == 0) {
//            println(i)
//        }
//    }

//    println("N =")
//    var n = readln().toInt()
//    var d = 0
//    while (n > 0) {
//        var c = n % 10
//        d += c
//        n /= 10
//    }
//    println(d)

//    println("N =")
//    val s = readln()
//    var l = s.length - 1
//    var n = s.toInt()
//    val c = n
//    var res = 0
//    while (n > 0){
//        val k = n % 10
//        res += k * 10.0.pow(l).toInt()
//        n /= 10
//        l--
//
//    }
//    println(res)

//    println("N =")
//    val s = readln()
//    var l = s.length - 1
//    var n = s.toInt()
//    val c = n
//    var res = 0
//    while (n > 0){
//        val k = n % 10
//        res += k * 10.0.pow(l).toInt()
//        n /= 10
//        l--
//
//    }
//    val pal = c == res
//    println(pal)

//    println("N =")
//    val n = readln().toInt()
//    val m = sqrt(n.toDouble()).toInt()
//    var i = 2
//    while (i <= m) {
//        if (n % i == 0) {
//            break
//        }
//        i++
//    }
//    println(i == m + 1)

//    println("A =")
//    val a = readln().toInt()
//    println("B =")
//    val b = readln().toInt()
//    var c = a
//    var d = b
//    while (d != 0){
//        val t = d
//        d = c % d
//        c = t
//
//    }
//    println("Nod($a;$b) = $c")

//    println("A =")
//    val a = readln().toInt()
//    println("B =")
//    val b = readln().toInt()
//    var c = a
//    var d = b
//    while (d != 0){
//        val t = d
//        d = c % d
//        c = t
//    }
//    val nok = (a*b)/c
//    println("Nok($a;$b) = $nok")

//    println("N =")
//    var n = readln().toInt()
//    println("P =")
//    var pow = readln().toInt()
//    var count = 1
//
//    while (pow > 0) {
//        count *= n
//        println(count)
//        pow--
//    }
//    println(count)

//    println("N =")
//    var n = readln().toInt()
//    var count = 0
//    while (n != 0){
//        n /= 10
//        count++
//    }
//    println(count)

//    println("N =")
//    val n = readln().toInt()
//    var f1 = 1.0
//    var f2 = 1.0
//
//    for (k in 3 ..< n+1) {
//        var f3 = f1 + f2
//        f1 = f2
//        f2 = f3
//        println(f3)
//    }

//    println("N =")
//    val n = readln().toInt()
//    var summ = 0.0
//    var i = 0
//
//    while (i <= n) {
//        summ += readln().toInt()
//        i++
//    }
//    println(summ / n)

//    println("N =")
//    val n = input.nextInt()
//    var max = Int.MIN_VALUE
//    for(i in 1 .. n){
//        val x = input.nextInt()
//        if(x > max) {
//            max = x
//        }
//    }
//    println(max)

//    println("N =")
//    val n = readln().toInt()
//    val day = when (n) {
//        1 -> "Monday"
//        2 -> "Tuesday"
//        3 -> "Wednesday"
//        4 -> "Thursday"
//        5 -> "Friday"
//        6 -> "Saturday"
//        7 -> "Sunday"
//        else -> "error"
//    }
//    println(day)

//    println("D =")
//    val d = readln().toInt()
//    println("M =")
//    val m = readln().toInt()
//    val date = when (m) {
//        1, 3, 5, 7, 8, 10, 12 -> {
//            if (d < 32) d
//            else 0
//        }
//        2 -> {
//            if (d < 29) d
//            else 0
//        }
//        4, 6, 9, 11 -> {
//            if (d < 31) d
//            else 0
//        }
//        else -> 0
//    }
//
//    if(date != 0){
//        when(m) {
//            1 -> println("January $date")
//            2 -> println("February $date")
//            3 -> println("March $date")
//            4 -> println("April $date")
//            5 -> println("May $date")
//            6 -> println("June $date")
//            7 -> println("July $date")
//            8 -> println("August $date")
//            9 -> println("September $date")
//            10 -> println("October $date")
//            11 -> println("November $date")
//            12 -> println("December $date")
//            else -> println("error")
//        }
//    } else {
//        println("error")
//    }

//    println("S =")
//    val s = readln().toDouble()
//    println("P =")
//    val p = readln().toDouble()
//    var m = 0
//    var count = s
//    while (count <= 2 * s){
//        count += s * p / 100
//        m++
//    }
//
//    println("y = $m")
//    println("count = $count")

//    println("S =")
//    val s = readln().toDouble()
//    println("P =")
//    val p = readln().toDouble()
//    var y = 0
//    var count = s
//    while (count <= 2 * s){
//        count += s * p / 100
//        y++
//    }
//
//    println("y = $y")
//    println("count = $count")

    println("N =")
    val n = readln().toInt()
    var i = readln().toInt()
    var count = 0
    while (i <= n) {
        if (i % 2 == 0) {
            println("$i ")
            count++
        }
        i++
    }
    println()
}