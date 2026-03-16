import java.util.Scanner
import kotlin.math.abs
import kotlin.math.pow
import kotlin.math.sqrt

fun main() {
    val input = Scanner(System.`in`)
//    println("N =")
//    val n = readln().toInt()
//    var count = 0
//    for (i in 1..(2 * n - 1) step 2) {
//        count += i
//    }
//    println(count)

//    println("A =")
//    val a = readln().toDouble()
//    println("N =")
//    val n = readln().toInt()
//    var count = 1.0
//    for (i in 1 .. n) {
//        count *= a
//    }
//    println(count)

//    println("A =")
//    val a = readln().toDouble()
//    println("N =")
//    val n = readln().toInt()
//    var count = 1.0
//    for (i in 1 .. n) {
//        count *= a
//        println("$a nin $i darejesi = $count")
//    }

//    println("A =")
//    val a = readln().toDouble()
//    println("N =")
//    val n = readln().toInt()
//    var count = 1.0
//    var summ = 0.0
//    for (i in 0 .. n) {
//        summ += count
//        count *= a
//    }
//    println(summ)

//    println("A =")
//    val a = readln().toDouble()
//    println("N =")
//    val n = readln().toInt()
//    var count = 1.0
//    var summ = 1.0
//    for (i in 1 .. n) {
//        count *= a
//        summ += (-1.0).pow( i) * count
//    }
//    println(summ)

//    println("N =")
//    val n = readln().toInt()
//    var summ = 1.0
//    for (i in 1 .. n) {
//        summ += (-1.0).pow(i +1) * (i*10) / 10
//    }
//    println(summ)

//    println("N =")
//    val n = readln().toInt()
//    var count = 1.0
//    for (i in 1 .. n) {
//        count *= i
//    }
//    println(count)

//    println("N =")
//    val n = readln().toInt()
//    var count = 0.0
//    var fak = 1
//    for (i in 1 .. n) {
//        fak *= i
//        count += fak
//    }
//    println(count)

//    println("N =")
//    val n = readln().toInt()
//    var count = 0.0
//    var fak = 1
//    for (i in 1 .. n) {
//        fak *= i
//        count += 1/fak
//    }
//    println(count)

//    println("X =")
//    val x = readln().toInt()
//    println("N =")
//    val n = readln().toInt()
//    var pow = 1.0
//    var summ = 1.0
//    var fak = 1
//    for (i in 1 .. n) {
//        pow *= x
//        fak *= i
//        summ += pow/fak
//    }
//    println(summ)

//    println("X =")
//    val x = readln().toDouble()
//    println("N =")
//    val n = readln().toInt()
//    var summ = 1.0
//    var fak = 1
//    for (i in 0..n ) {
//        if(i != 0) {
//            fak *= i
//        }
//
//        for(j in i + i .. 2 * i + 1){
//            fak *= j
//        }
//        summ += (-1.0).pow(i) * x.pow(2 * i + 1) / fak
//    }
//    println(summ)

//    println("X =")
//    val x = readln().toDouble()
//    println("N =")
//    val n = readln().toInt()
//    var summ = 1.0
//    var fak = 1
//    for (i in 1..n ) {
//
//        for(j in i + i .. 2 * i){
//            fak *= j
//        }
//        summ += (-1.0).pow(i) * x.pow(2 * i) / fak
//    }
//    println(summ)

//    println("X =")
//    val x = readln().toDouble()
//    println("N =")
//    val n = readln().toInt()
//    var summ = 1.0
//    for (i in 1..n ) {
//        summ += (-1.0).pow(i-1) * x.pow(i) / i
//    }
//    println(summ)

//    println("X =")
//    val x = readln().toDouble()
//    println("N =")
//    val n = readln().toInt()
//    var summ = 1.0
//    var temper = 1
//    for (i in 1..2*n+1 step 2) {
//        summ += temper * x.pow(i) / i
//        temper *= -1
//    }
//
//    println(summ)

//    println("X =")
//    val x = readln().toDouble()
//    println("N =")
//    val n = readln().toInt()
//    var summ = 0.0
//    for (i in 0..n ) {
//       var top = 1.0
//       var b = 1.0
//        for (j in 1 .. 2*n-1) {
//            if (j%2==1) top *= j
//        }
//        for (j in 2 .. 2*n) {
//            if (j%2==0) b *= j
//        }
//        b *= (2*i+1)
//
//        summ += top / b * (x).pow(2*i+1)
//    }
//    println(summ)

//    var chs = 1.0
//    var znm = 1.0
//    for(j in 1 .. i){
//        chs *= (2*j-1)
//        znm *= (2*j)
//    }
//
//    znm *= (2*i+1)
//    summ += chs/znm * (x).pow(2*i+1)

    println("N =")
    val n = readln().toInt()
    var f = 1.0

    for (k in 3 .. n) {
        f = f+f
        println(f)
    }

//    println("N =")
//    val n = readln().toInt()
//    var a = 2.0
//    println(a)
//    for (i in 1 ..< n) {
//        var aNext = 2 + 1 / a
//        println(aNext)
//        a = aNext
//    }
//
//    println("N =")
//    val n = readln().toInt()
//    var a = 1.0
//    println(a)
//    for (k in 1 ..< n) {
//        var aNext = (a + 1) / k
//        println(aNext)
//        a = aNext
//    }

//    println("N =")
//    val n = readln().toInt()
//    var f1 = 1.0
//    var f2 = 1.0
//
//    for (k in 3 ..< n) {
//        var f3 = f1 + f2
//        f1 = f2
//        f2 = f3
//        println(f3)
//    }

//    println("N =")
//    val n = readln().toInt()
//    var aa = 1.0
//    var ab = 2.0
//    for (k in 3 ..< n) {
//        var aNext = (aa + 2*ab) / 3
//        aa = ab
//        ab = aNext
//        println(aNext)
//    }
//
//    println("N =")
//    val n = readln().toInt()
//    var aa = 1.0
//    var ab = 2.0
//    var ac = 3.0
//    for (k in 4 ..< n) {
//        var aNext = (ac + ab - 2*aa)
//        aa = ab
//        ab = ac
//        ac = aNext5
//        println(aNext)
//    }

//    println("N =")
//    var n = readln().toInt()
//    println("K =")
//    var k = readln().toInt()
//    var summ = 0.0
//
//    for(i in 1 .. n){
//        var p = 1
//        for(j in 1 .. k){
//            p *= i
//        }
//        summ += p
//    }
//    println(summ)
//
//    println("N =")
//    var n = readln().toInt()
//    var summ = 0.0
//    var m = n
//    for (i in 1 .. n){
//        var p = 1.0
//        for (j in 1 .. m) {
//            p *= i
//        }
//        summ += p
//    }
//    println(summ)

//    println("N =")
//    var n = readln().toInt()
//    var summ = 0.0
//    var m = n
//    for (i in 1 .. n){
//        var p = 1.0
//        for (j in 1 .. m) {
//            p *= i
//        }
//        summ += p
//        m--
//    }
//    println(summ)

//    println("A =")
//    var a = readln().toInt()
//    println("B =")
//    var b = readln().toInt()
//    for (i in a .. b) {
//        for (j in 1 .. i) {
//            print("$i ")
//        }
//        println()
//    }

//    println("A =")
//    val a = readln().toInt()
//    println("B =")
//    val b = readln().toInt()
//    var count = 1
//    for (i in a .. b) {
//        for (j in 1 .. count) {
//            print("$i ")
//        }
//        count++
//        println()
//    }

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

//    println("N =")
//    val n = readln().toInt()
//    val mark = when (n) {
//        1 -> "Плохо"
//        2 -> "Неудовлетворительно"
//        3 -> "Удовлетворительно"
//        4 -> "Хорошо"
//        5 -> "Отлично"
//        else -> "error"
//    }
//    println(mark)

//    println("N =")
//    val n = readln().toInt()
//    val month = when (n) {
//        1, 2, 12 -> "Зима"
//        3, 4, 5 -> "Весна"
//        6, 7, 8 -> "Лето"
//        9, 10, 11 -> "Осень"
//        else -> "error"
//    }
//    println(month)

//    println("N =")
//    val n = readln().toInt()
//    val t = when (n) {
//        1 -> "Январь 31 дней"
//        2 -> "Февраль 28 дней"
//        3 -> "Март 31 дней"
//        4 -> "Апрель 30 дней"
//        5 -> "Май 31 дней"
//        6 -> "Июнь 30 дней"
//        7 -> "Июль 31 дней"
//        8 -> "Август 31 дней"
//        9 -> "Сентябрь 30 дней"
//        10 -> "Октябрь 31 дней"
//        11 -> "Ноябрь 30 дней"
//        12 -> "Декабрь 31 дней"
//        else -> "error"
//    }
//    println(t)

//    println("N =")
//    val n = readln().toInt()
//    println("A =")
//    val a = readln().toDouble()
//    println("B =")
//    val b = readln().toDouble()
//    val result = when (n) {
//        1 -> a+b
//        2 -> a-b
//        3 -> a*b
//        4 -> a/b
//        else -> "error"
//    }
//    println(result)

//    println("N =")
//    val n = readln().toInt()
//    println("D =")
//    val d = readln().toDouble()
//    val result = when (n) {
//        1 -> 0.1*d
//        2 -> 1000*d
//        3 -> 1*d
//        4 -> 0.001*d
//        5 -> 0.01*d
//        else -> "error"
//    }
//    println(result)

//    println("N =")
//    val n = readln().toInt()
//    println("M =")
//    val m = readln().toDouble()
//    val result = when (n) {
//        1 -> 1*m
//        2 -> 0.000001*m
//        3 -> 0.001*m
//        4 -> 1000*m
//        5 -> 100*m
//        else -> "error"
//    }
//    println(result)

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

//    println("D =")
//    val d = readln().toInt()
//    println("M =")
//    var m = readln().toInt()
//    val date = when (m) {
//        1, 3, 5, 7, 8, 10, 12 -> {
//            if (d < 31) d+1
//            else if (d == 31) {
//                m++
//                1
//            }
//            else 0
//        }
//        2 -> {
//            if (d < 28) d+1
//            else if (d == 28) {
//                m++
//                1
//            }
//            else 0
//        }
//        4, 6, 9, 11 -> {
//            if (d < 30) d+1
//            else if (d == 30) {
//                m++
//                1
//            }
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
//            2 -> {
//                if (d <= 28 && d != 1) d - 1
//                else if (d == 1) {
//                    m--
//                    when (m) {
//                        1, 3, 5, 7, 8, 10, 12 -> 31
//                        4, 6, 9, 11 -> 30
//                        else -> 28
//                    }
//                } else 0
//            }
//            4, 6, 9, 11 -> {
//                if (d <= 30 && d != 1) d - 1
//                else if (d == 1) {
//                    m--
//                    when (m) {
//                        2 -> 28
//                        1, 3, 5, 7, 8, 10, 12 -> 31
//                        else -> 30
//                    }
//                } else 0
//            }
//            else -> 0
//        }
//
//        if (date != 0) {
//            when (m) {
//                1 -> println("January $date")
//                2 -> println("February $date")
//                3 -> println("March $date")
//                4 -> println("April $date")
//                5 -> println("May $date")
//                6 -> println("June $date")
//                7 -> println("July $date")
//                8 -> println("Avgust $date")
//                9 -> println("September $date")
//                10 -> println("October $date")
//                11 -> println("November $date")
//                12 -> println("December $date")
//                else -> println("error")
//            }
//        } else {
//            println("error")
//        }


//    println("C =")
//    val c = readln().toString()
//    println("N =")
//    var n = readln().toInt()
//    val jol = when(c){
//        "С" -> {
//            when(n){
//                0 -> "C"
//                1 -> "З"
//                -1 -> "В"
//                else -> "error"
//            }
//        }
//        "Ю" -> {
//            when(n){
//                0 -> "Ю"
//                1 -> "В"
//                -1 -> "З"
//                else -> "error"
//            }
//        }
//        "З" -> {
//            when(n){
//                0 -> "З"
//                1 -> "Ю"
//                -1 -> "С"
//                else -> "error"
//            }
//        }
//        "В" -> {
//            when(n){
//                0 -> "В"
//                1 -> "С"
//                -1 -> "Ю"
//                else -> "error"
//            }
//        }
//        else -> 0
//    }
//    println(jol)

//    println("C =")
//    val c = readln().toString()
//    println("N1 =")
//    var n1 = readln().toInt()
//    println("N2 =")
//    var n2 = readln().toInt()
//    val jol = when(c){
//        "С" -> {
//            when(n1){
//                0 -> "C"
//                1 -> "З"
//                -1 -> "В"
//                2 -> "Ю"
//                else -> "error"
//            }
//        }
//        "Ю" -> {
//            when(n1){
//                0 -> "Ю"
//                1 -> "В"
//                -1 -> "З"
//                2 -> "C"
//                else -> "error"
//            }
//        }
//        "З" -> {
//            when(n1){
//                0 -> "З"
//                1 -> "Ю"
//                -1 -> "С"
//                2 -> "В"
//                else -> "error"
//            }
//        }
//        "В" -> {
//            when(n1){
//                0 -> "В"
//                1 -> "С"
//                -1 -> "Ю"
//                2 -> "В"
//                else -> "error"
//            }
//        }
//        else -> 0
//    }
//    val result = when(jol){
//        "С" -> {
//            when(n2){
//                0 -> "C"
//                1 -> "З"
//                -1 -> "В"
//                2 -> "Ю"
//                else -> "error"
//            }
//        }
//        "Ю" -> {
//            when(n2){
//                0 -> "Ю"
//                1 -> "В"
//                -1 -> "З"
//                2 -> "C"
//                else -> "error"
//            }
//        }
//        "З" -> {
//            when(n2){
//                0 -> "З"
//                1 -> "Ю"
//                -1 -> "С"
//                2 -> "В"
//                else -> "error"
//            }
//        }
//        "В" -> {
//            when(n2){
//                0 -> "В"
//                1 -> "С"
//                -1 -> "Ю"
//                2 -> "В"
//                else -> "error"
//            }
//        }
//        else -> 0
//    }
//    println(result)

//    println("N =")
//    var n = readln().toDouble()
//    println("F =")
//    var f = readln().toString()
//    val pi = 3.14
//    val result = when(f) {
//        "R" -> {
//            println("R = $n")
//            println("D = ${n * 2}")
//            println("L = ${2 * pi * n}")
//            println("S = ${pi * (n).pow(2.0)}")
//        }
//        "D" -> {
//            println("R = ${n / 2}")
//            println("D = $n")
//            println("L = ${2 * pi * (n / 2)}")
//            println("S = ${pi * (n / 2).pow(2.0)}")
//        }
//        "L" -> {
//            println("R = ${n / 2 / pi}")
//            println("D = ${n / pi}")
//            println("L = $n")
//            println("S = ${pi * (n / 2 / pi).pow(2.0)}")
//        }
//        "S" -> {
//            println("R = ${(n/n) / pi}")
//            println("D = ${((n/n) / pi)*2}")
//            println("L = ${((n/n) / pi)*2*pi}")
//            println("S = $n")
//        }
//        else -> "error"
//    }
//    println(result)

//    println("N =")
//    var n = readln().toDouble()
//    println("F =")
//    var f = readln().toString()
//    val result = when(f) {
//        "a" -> {
//            println("a = $n")
//            println("c = ${n *sqrt(2.0)}")
//            println("h = ${(n *sqrt(2.0))/2}")
//            println("S = ${(n *sqrt(2.0))*(n *sqrt(2.0))/4}")
//        }
//        "c" -> {
//            println("a = ${n /sqrt(2.0)}")
//            println("c = $n")
//            println("h = ${n/2}")
//            println("S = ${n*(n/2)}")
//        }
//        "h" -> {
//            println("a = ${(n*2) /sqrt(2.0)}")
//            println("c = ${n*2}")
//            println("h = $n")
//            println("S = ${(n*2)*(n/2)}")
//        }
//        "S" -> {
//            println("a = ${sqrt(2*n)}")
//            println("c = ${(2 *sqrt(n))}")
//            println("h = ${sqrt(n)}")
//            println("S = $n")
//        }
//        else -> "error"
//    }
//    println(result)


//    var input1 = readln().toDouble()
//    var command = readln().toInt()
//
//    val t = sqrt(3.0)
//
//    val a = when(command) {
//        1 -> input1
//        2 -> input1 * 6 / t
//        3 -> input1 * t
//        4 -> 4 * sqrt(input1 / t)
//        else -> 0.0
//    }
//
//    if(a != 0.0){
//        val r1 = a * t / 6
//        val r2 = 2 * r1
//        val s = a.pow(2) * t / 4
//
//        when(command){
//            1 -> println("r1= $r1, r2 = $r2, s = $s")
//            2 -> println("a = $a, r2 = $r2, s = $s")
//            3 -> println("a = $a, r1 = $r1, s = $s")
//            4 -> println("a = $a, r1 = $r1, r2 = $r2")
//        }
//    }

//    println("N =")
//    var n = readln().toDouble()
//    println("F =")
//    var f = readln().toInt()
//
//    val a = when(f) {
//        1 -> n
//        2 -> n / sqrt(2.0)
//        3 -> n * 2/ sqrt(2.0)
//        4 -> n*2 *(n * 2/ sqrt(2.0)) /2
//        else -> 0.0
//    }
//
//    if(a != 0.0){
//        val c = a * sqrt(2.0)
//        val h = c/2
//        val s = c*h/2
//
//        when(f){
//            1 -> println("c = $c, h = $h, s = $s")
//            2 -> println("a = $a, h = $h, s = $s")
//            3 -> println("a = $a, c = $c, s = $s")
//            4 -> println("a = $a, c = $c, h = $h")
//        }
//    }

//    println("N =")
//    var n = readln().toDouble()
//    println("F =")
//    var f = readln().toInt()
//    val pi = 3.14
//
//    val r = when(f) {
//        1 -> n
//        2 -> n / 2
//        3 -> n/2/pi
//        4 -> sqrt(n/pi)
//        else -> 0.0
//    }
//
//    if(r != 0.0) {
//        val d = r*2
//        val l = r * pi * 2
//        val s = pi * (r).pow(2.0)
//
//        when (f) {
//            1 -> println("d= $d, l = $l, s = $s")
//            2 -> println("r = $r, l = $l, s = $s")
//            3 -> println("r = $r, d = $d, s = $s")
//            4 -> println("r = $r, d = $d, l = $l")
//        }
//    }

//    println("N =")
//    var n = readln().toInt()
//    println("M =")
//    var m = readln().toInt()
//
//    val d = when(n) {
//        6 -> "Шестёрка"
//        7 -> "Семёрка"
//        8 -> "Восьмёрка"
//        9 -> "Девятка"
//        10 -> "Десятка"
//        11 -> "Валет"
//        12 -> "Дама"
//        13 -> "Король"
//        14 -> "Туз"
//        else -> "error"
//    }
//
//    val mast = when(m) {
//        1 -> "пики"
//        2 -> "трефы"
//        3 -> "бубны"
//        4 -> "червы"
//        else -> "error"
//    }
//    println("$d $mast")

//    println("Age =")
//    val age = readln().toInt()
//
//    val des = age / 10
//    val ed = age % 10
//    val text1 = when(des) {
//        2 -> "Двадцать"
//        3 -> "Тридцать"
//        4 -> "Сорок"
//        5 -> "Пятьдесят"
//        6 -> "Щестьдесят"
//        else -> "error"
//    }
//
//    val text2 = when(ed) {
//        1 -> "один"
//        2 -> "два"
//        3 -> "три"
//        4 -> "четыре"
//        5 -> "пять"
//        6 -> "шесть"
//        7 -> "семь"
//        8 -> "восемь"
//        9 -> "девять"
//        else -> ""
//    }
//
//    val text3 = when(ed) {
//        1 -> "год"
//        2, 3, 4 -> "года"
//        5, 6, 7, 8, 9, 0 -> "лет"
//        else -> "error"
//    }
//    println("$text1 $text2 $text3")

//    println("n =")
//    val n = readln().toInt()
//    val des = n / 10
//    val ed = n % 10
//    var result = ""
//
//    if (n in 11..19) {
//        result += when (ed) {
//            1 -> "Одиннадцать"
//            2 -> "Двенадцать"
//            3 -> "Тринадцать"
//            4 -> "Четырнадцать"
//            5 -> "Пятьнадцать"
//            6 -> "Шестьнадцать"
//            7 -> "Семьнадцать"
//            8 -> "Восемьнадцать"
//            else -> "Девятьнадцать"
//        }
//    } else {
//        result += when (des) {
//            1 -> "Тен"
//            2 -> "Двадцать"
//            3 -> "Тридцать"
//            else -> "Сорок"
//        }
//        result += when (ed) {
//            1 -> " Один"
//            2 -> " Два"
//            3 -> " Три"
//            4 -> " Четыре"
//            5 -> " Пять"
//            6 -> " Шесть"
//            7 -> " Семь"
//            8 -> " Восемь"
//            9 -> " Девять"
//            else -> ""
//        }
//    }
//
//    println(result + " учебных заданий")

//    println("n =")
//    val n = readln().toInt()
//    val sot = n / 100
//    val des = n / 10
//    val ed = n % 10
//    var result = ""
//
//    result += when (sot) {
//        1 -> "Сто"
//        2 -> "Двесте"
//        3 -> "Тристо"
//        4 -> "Четыресто"
//        5 -> "Пятьсот"
//        6 -> "Шестьсот"
//        7 -> "Семьсот"
//        8 -> "Восемьсот"
//        else -> "Девятьсот"
//    }
//
//    if (n in 11..19) {
//        result += when (ed) {
//            1 -> "Одиннадцать"
//            2 -> "Двенадцать"
//            3 -> "Тринадцать"
//            4 -> "Четырнадцать"
//            5 -> "Пятьнадцать"
//            6 -> "Шестьнадцать"
//            7 -> "Семьнадцать"
//            8 -> "Восемьнадцать"
//            else -> "Девятьнадцать"
//        }
//    } else {
//        result += when (des) {
//            1 -> " Тэн"
//            2 -> " Двадцать"
//            3 -> " Тридцать"
//            4 -> " Cорок"
//            5 -> " Пятьдесят"
//            6 -> " Шестьдесят"
//            7 -> " Семьдесят"
//            8 -> " Восемьдесят"
//            else -> " Девяноста"
//        }
//        result += when (ed) {
//            1 -> " Один"
//            2 -> " Два"
//            3 -> " Три"
//            4 -> " Четыре"
//            5 -> " Пять"
//            6 -> " Шесть"
//            7 -> " Семь"
//            8 -> " Восемь"
//            9 -> " Девять"
//            else -> ""
//        }
//    }
//
//    println(result)

//    println("Y =")
//    val year = readln().toInt()
//
//    val n = year - 1984
//
//    val animal = when((n % 12 + 12) % 12) {
//        0 -> " крыса"
//        1 -> " корова"
//        2 -> " тигр"
//        3 -> " зайц"
//        4 -> " дракон"
//        5 -> " змея"
//        6 -> " лошадь"
//        7 -> " овца"
//        8 -> " обезъяна"
//        9 -> " курица"
//        10 -> " собака"
//        else -> " свинья"
//    }
//
//    val color = when(((n % 10) / 2 + 5)%5) {
//        1 -> "зелёный"
//        2 -> "красный"
//        3 -> "желтый"
//        4 -> "белый"
//        else -> "черный"
//    }
//    println("год $color $animal")
//
//    println("D =")
//    val day = readln().toInt()
//    println("M =")
//    val month = readln().toInt()
//    val

    
}