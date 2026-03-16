import kotlin.math.pow
import kotlin.math.sqrt

fun main() {
//    val a = readln().toInt()
//    val b = readln().toInt()
//
//    var c = a
//    while (c >= b){
//        c -= b
//    }
//
//    println("$a % $b = $c")

//    val a = readln().toInt()
//    val b = readln().toInt()
//    var count = 0
//    var c = a
//    while (c >= b){
//        c -= b
//        count ++
//    }
//
//    println("$a / $b = $count")

//    println("N =")
//    val n = readln().toInt()
//    println("K =")
//    val k = readln().toInt()
//    var count = 0
//    var c = n
//    while (c >= k){
//        c -= k
//        count ++
//    }
//
//    println("$n / $k = $count")
//    println("$n % $k = $c")

//    println("N =")
//    val n = readln().toInt()
//    var count = 1
//    var c = n
//    while (c > count){
//        count *= 3
//    }
//    println(count == n)

//    println("N =")
//    val n = readln().toInt()
//    var count = 0
//    var c = n
//    while (n > 1){
//        c /= 2
//        count++
//    }
//
//    println("k = $count")

//    println("N =")
//    val n = readln().toDouble()
//    var count = 1.0
//    var c = n
//    while (c > 0){
//        count *= c
//        c -= 2
//    }
//
//    println(count)

//    println("N =")
//    val n = readln().toInt()
//    var k = 0
//    var kvadrat = 0
//    while (n >= kvadrat){
//        k++
//        kvadrat = k*k
//    }
//
//    println("k = $k")

//    println("N =")
//    val n = readln().toInt()
//    var k = 0
//    while (k * k <= n){
//        k++
//    }
//
//    println("k = $k")

//    println("N =")
//    val n = readln().toDouble()
//    var k = 0
//    while ((k+1.0).pow(2.0) <= n){
//        k++
//    }
//
//    println("k = $k")

//    println("N =")
//    val n = readln().toInt()
//    var k = 0
//    while (3.0.pow(k) <= n){
//        k++
//    }
//
//    println("k = $k")

//    println("N =")
//    val n = readln().toInt()
//    var k = 0
//    while (3.0.pow(k+1) < n){
//        k++
//    }
//
//    println("k = $k")

//    println("N =")
//    val n = readln().toInt()
//    var k = 0
//    var count = 0
//    while (count <= n){
//        k++
//        count += k
//    }
//
//    println("k = $k")
//    println("count = $count")

//    println("N =")
//    val n = readln().toInt()
//    var k = 0
//    var count = 0
//    while (count + (k+1) <= n){
//        k++
//        count += k
//    }
//
//    println("k = $k")
//    println("count = $count")

//    println("A =")
//    val a = readln().toDouble()
//    var k = 1.0
//    var count = 0.0
//    while (count <= a){
//        count += 1 / k
//        k++
//    }
//
//    println("k = $k")
//    println("count = $count")

//    println("A =")
//    val a = readln().toDouble()
//    var k = 1.0
//    var count = 0.0
//    while (count + 1.0/(k+1) <= a){
//        count += 1 / k
//        k++
//    }
//
//    println("k = $k")
//    println("count = $count")

    println("S =")
    val s = readln().toDouble()
    println("P =")
    val p = readln().toDouble()
    var m = 0
    var count = s
    while (count <= 2 * s){
        count += s * p / 100
        m++
    }

    println("m = $m")
    println("count = $count")

//    println("P =")
//    val p = readln().toDouble()
//    var day = 1
//    var days = 10.0
//    var count = 10.0
//    while (count <= 200){
//        day++
//        days += days * p / 100
//        count += days
//    }
//
//    println("days = $day")
//    println("summ = $count")

//    println("N =")
//    val n = readln().toInt()
//    var c = n
//    while (c > 0){
//        print(c % 10)
//        c /= 10
//    }
//    println(c)

//    println("N =")
//    val n = readln().toInt()
//    var c = n
//    var count = 0
//    var summ = 0
//    while (c > 0){
//        summ += c % 10
//        c /= 10
//        count++
//    }
//    println("кол-во = $count")
//    println("сумма = $summ")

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
//    println("$res $c")
//    val pal = c == res
//    println(pal)
//    println("${res + c}")
//    var isEven = res % 2 == 0
//    println(isEven)

//    println("N =")
//    val n = readln().toInt()
//    var c = n
//    var count2 = 0
//    while (c > 0){
//        if (c % 10 == 2) {
//            count2++
//        }
//        c /= 10
//    }
//
//    println(count2 > 0)

//    println("N =")
//    val n = readln().toInt()
//    var c = n
//    var count2 = 0
//    while (c > 0){
//        if (c % 2 > 0) {
//            count2++
//        }
//        c /= 10
//    }
//
//    println(count2 > 0)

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
//        println("$c, $d")
//    }
//    println("Nod($a;$b) = $c")

//    println("N =")
//    val n = readln().toInt()
//    var f1 = 1
//    var f2 = 1
//    var f = f1+f2
//    while (f < n){
//        println(f)
//        f1 = f2
//        f2 = f
//        f = f1+f2
//    }
//    println(f2 == n)

//    println("N =")
//    val n = readln().toInt()
//    var f1 = 1
//    var f2 = 1
//    var f = f1+f2
//    while (f <= n){
//        f1 = f2
//        f2 = f
//        f = f1 + f2
//    }
//    println("result = $f")


//    println("N =")
//    val n = readln().toInt()
//    var f1 = 1
//    var f2 = 1
//    var f = f1+f2
//    while (f <= n){
//        println(f)
//        f1 = f2
//        f2 = f
//        f = f1+f2
//    }
//    println("k-1 = $f1")
//    println("k+1 = $f")

//    println("N =")
//    val n = readln().toInt()
//    var f1 = 1
//    var f2 = 1
//    var f = f1+f2
//    var count = 0
//    while (f < n){
//        f1 = f2
//        f2 = f
//        f = f1+f2
//        count++
//    }
//    println(count)

//    println("E =")
//    val e = readln().toDouble()
//    var a = 2.0
//    var k = 1
//    while (true){
//        val anext = 2 +1 / a
//        k++
//        if(Math.abs(anext - a) < n) {
//            println("$k $a $anext")
//            break
//        }
//        a = anext
//    }

//    println("E =")
//    val e = readln().toDouble()
//    var a1 = 1.0
//    var a2 = 2.0
//    var k = 1
//    while (true){
//        k++
//        val anext = (a1 + a2*2)/ k
//
//        if(Math.abs(anext - a2) < e) {
//            println("$k $a2 $anext")
//            break
//        }
//        a1 = a2
//        a2 = anext
//    }

//    println("A =")
//    val a = readln().toInt()
//    println("B =")
//    val b = readln().toInt()
//    var otv = 1
//    for (i in 1 .. b) {
//        otv *= a
//    }
//    println(otv)


}