import java.util.Scanner
import kotlin.math.abs

fun main() {
    val input = Scanner(System.`in`)

//    val n = input.nextInt()
//    var array = IntArray(n)
//    array[0] = 1
//    print(array[0])
//
//    for(i in 1 until array.size) {
//        array[i] = array[i - 1] + 2
//        print("${array[i]} ")
//    }

//    val n = input.nextInt()
//    var array = IntArray(n)
//    array[0] = 2
//    print(array[0])
//
//    for(i in 1 until array.size) {
//        array[i] = array[i - 1] * 2
//        print(" ${array[i]}")
//    }

//    val n = input.nextInt()
//    val a = input.nextInt()
//    val d = input.nextInt()
//    var array = IntArray(n)
//    array[0] = a
//    print(array[0])
//    for (i in 1 until array.size) {
//        array[i] = a + i * d
//        print(" ${array[i]} ")
//    }

//    val n = input.nextInt()
//    val a = input.nextInt()
//    val d = input.nextInt()
//    var array = IntArray(n)
//    array[0] = a
//    print(array[0])
//    for (i in 1 until array.size) {
//        array[i] = array[i - 1] * d
//        print(" ${array[i]} ")
//    }

//    val n = input.nextInt()
//    var array = IntArray(n)
//    array[0] = 1
//    array[1] = 1
//    print(array[0])
//    for (i in 2 until array.size) {
//        array[i] = array[i - 1] + array[i - 2]
//        print(" ${array[i]} ")
//    }

//    val n = input.nextInt()
//    val a = input.nextInt()
//    val b = input.nextInt()
//    var array = IntArray(n)
//    array[0] = a
//    array[1] = b
//    print(array[0])
//    for (i in 2 until array.size) {
//        array[i] = array[i - 1] + array[i - 2]
//        print(" ${array[i]} ")
//    }

//    val n = input.nextInt()
//    var array = IntArray(n)
//    array[0] = 1
//    print(array[n])
//    for (i in array.size - 1 downTo 0) {
//        print(" ${array[i]} ")
//    }

//    val n = input.nextInt()
//    var k = 0
//    var array = IntArray(n)
//
//    for (i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    for(i in 0 until n){
//        if(array[i] % 2 == 1){
//            print("${array[i]} ")
//            k++
//        }
//    }
//    println(k)

//    val n = input.nextInt()
//    var k = 0
//    var array = IntArray(n)
//
//    for (i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    for(i in n - 1 downTo 0){
//        if(array[i] % 2 == 0){
//            print("${array[i]} ")
//            k++
//        }
//    }
//    println(k)

//    val n = input.nextInt()
//    var array = IntArray(n)
//
//    for (i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    for(i in 0 until n){
//        if(array[i] % 2 == 0){
//            print("${array[i]} ")
//        }
//    }
//    for(i in n - 1 downTo 0){
//        if(array[i] % 2 == 1){
//            print("${array[i]} ")
//        }
//    }

//    val n = input.nextInt()
//    val k = input.nextInt()
//    var array = IntArray(n)
//    for (i in 0 until array.size) {
//        array[i] = input.nextInt()
//    }
//    for(i in k until n step k){
//        print("${array[i]} ")
//    }

//    val n = input.nextInt()
//    var array = IntArray(n)
//    for (i in 0 until array.size) {
//        array[i] = input.nextInt()
//    }
//    for(i in 2 until n step 2){
//        print("${array[i]} ")
//    }

//    val n = input.nextInt()
//    var array = IntArray(n)
//    for (i in 0 until array.size) {
//        array[i] = input.nextInt()
//    }
//    for(i in n - 1 downTo 0 step 2){
//        print("${array[i]} ")
//    }

//    val n = input.nextInt() 14
//    var array = IntArray(n)
//    for (i in 0 until array.size) {
//        array[i] = input.nextInt()
//    }
//    for(i in 2 until n step 2){
//        print("${array[i]} ")
//    }
//    for(i in 1 until n step 2){
//        print("${array[i]} ")
//    }

//    val n = input.nextInt()
//    var array = IntArray(n)
//    for (i in 0 until array.size) {
//        array[i] = input.nextInt()
//    }
//    for(i in 1 until n step 2){
//        print("${array[i]} ")
//    }
//    var finish = n - 1
//
//    if(n % 2 == 0) finish--
//    for(i in finish downTo 0 step 2){
//        print("${array[i]} ")
//    }

//    val n = input.nextInt()
//    var array = IntArray(n)
//    for (i in 0 until array.size) {
//        array[i] = input.nextInt()
//    }
//    for (i in 0 until n / 2) {
//        print("${array[i]} ${array[n - 1 - i]} ")
//    }
//    if (n % 2 != 0) {
//        print("${array[n / 2]}")
//    }

//    val n = input.nextInt()
//    var array = IntArray(n){input.nextInt()}
//    var basi = 0
//    var aqiri = n -1
//    while (basi < aqiri) {
//        if (basi + 1 < aqiri) {
//            print("${array[aqiri]} ${array[basi + 1]} ")
//        }
//        if (aqiri - 1 > basi) {
//            print("${array[basi]} ${array[aqiri - 1]} ")
//        }
//        basi += 2
//        aqiri -= 2
//    }
//
//    if(basi == aqiri){
//        print("${array[basi]} ")
//    }


//    val n = 10
//    var array = IntArray(n)
//    for (i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    var ans = 0
//    for (i in 0 until n) {
//        if (array[i] < array[9]) {
//            print(" ${array[i]} ")
//        } else {
//            print(" 0 ")
//        }
//    }

//    val n = 10
//    var array = IntArray(n)
//    for (i in 0 until n) {
//        array[i] = input.nextInt()
//    }
//    for (i in 0 until n) {
//        if (array[i] > array[0] && array[i] < array[9]) {
//            print(" ${i+1} ")
//        } else {
//            print(" 0 ")
//        }
//    }

//    val n = input.nextInt()
//    val k = input.nextInt()
//    val l = input.nextInt()
//    val array = IntArray(n){input.nextInt()}
//    var sum = 0
//    for (i in 0 until n) {
//        if (array[i] >= array[k] && array[i] <= array[l]) {
//            sum += array[i]
//        }
//    }
//    println(sum)

//    val n = input.nextInt()
//    val k = input.nextInt()
//    val l = input.nextInt()
//    val array = IntArray(n){input.nextInt()}
//    var sum = 0
//    var count = 0
//    for (i in 0 until n) {
//        if (array[i] >= array[k] && array[i] <= array[l]) {
//            sum += array[i]
//            count++
//        }
//    }
//    println(sum/count.toDouble())

//    val n = input.nextInt()
//    val k = input.nextInt()
//    val l = input.nextInt()
//    val array = IntArray(n){input.nextInt()}
//    var sum = 0
//    for (i in 0 until n) {
//        if (array[i] < array[k] && array[i] > array[l]) {
//            sum += array[i]
//        }
//    }
//    println(sum)

//    val n = input.nextInt()
//    val k = input.nextInt()
//    val l = input.nextInt()
//    val array = IntArray(n){input.nextInt()}
//    var sum = 0
//    var count = 0
//    for (i in 0 until n) {
//        if (array[i] < array[k] && array[i] > array[l]) {
//            sum += array[i]
//            count++
//        }
//    }
//    println(sum/count.toDouble())

//    val n = input.nextInt()
//    val array = IntArray(n){input.nextInt()}
//
//    var d = array[1] - array[0]
//    for (i in 2 until n) {
//        if (d != array[i] - array[i - 1]) {
//            d = 0
//            break
//        }
//    }
//    println(d)

//    val n = input.nextInt()
//    val array = IntArray(n){input.nextInt()}
//
//    var d = array[1] / array[0]
//    for (i in 2 until n) {
//        if (array[i] * array[i - 2] != array[i - 1] * array[i - 1]) {
//            d = 0
//            return
//        }
//    }
//    println(d)

//    val n = input.nextInt()
//    val array = IntArray(n){input.nextInt()}
//
//
//    for (i in 1 until n) {
//        if (array[i] % 2 == array[i - 1] % 2) {
//            println(i)
//            return
//        }
//    }
//    println(0)

//    val n = input.nextInt()
//    val array = IntArray(n){input.nextInt()}
//
//
//    for (i in 1 until n) {
//        if (array[i] * array[i - 1] > 0) {
//            println(i)
//            return
//        }
//    }
//    println(0)

//    val n = input.nextInt()
//    val array = IntArray(n){input.nextInt()}
//    var min = Int.MAX_VALUE
//    array[2] = min
//
//    for (i in 2 until n step 2) {
//        if (array[i] < min) {
//            min = array[i]
//        }
//    }
//    println(min)

//    val n = input.nextInt()
//    val array = IntArray(n){input.nextInt()}
//    var max = Int.MIN_VALUE
//    array[1] = max
//
//    for (i in 1 until n step 2) {
//        if (array[i] > max) {
//            max = array[i]
//        }
//    }
//    println(max)

//    val n = input.nextInt()
//    val array = IntArray(n){input.nextInt()}
//    var count = 0
//    for (i in 0 until n - 1) {
//        if (array[i] > array[i + 1]) {
//            print("$i ")
//            count++
//        }
//    }
//    println(count)

//    val n = input.nextInt()
//    val array = IntArray(n){input.nextInt()}
//    var count = 0
//    for (i in n - 2 downTo 0) {
//        if (array[i] > array[i - 1]) {
//            print("$i ")
//            count++
//        }
//    }
//    println(count)

//    val n = input.nextInt()
//    val array = IntArray(n){input.nextInt()}
//    for (i in 1 until n - 1) {
//        if (array[i] < array[i + 1] && array[i] < array[i - 1]) {
//            print("$i ")
//        }
//    }

//    val n = input.nextInt()
//    val array = IntArray(n){input.nextInt()}
//    for (i in n - 2 downTo 1) {
//        if (array[i] > array[i + 1] && array[i] > array[i - 1]) {
//            print("$i ")
//        }
//    }

    //34
//    val n = input.nextInt()
//    var max = Int.MIN_VALUE
//    val array = IntArray(n) { input.nextInt() }
//    for (i in 1 until n - 1) {
//        if (array[i] < array[i + 1] && array[i] < array[i - 1]) {
//            if (array[i] > max) max = array[i]
//        }
//    }
//    if(max == Int.MIN_VALUE) max = 0
//
//    println(max)

//    val n = input.nextInt()
//    var min = Int.MAX_VALUE
//    val array = IntArray(n) { input.nextInt() }
//    for (i in 1 until n - 1) {
//        if (array[i] > array[i + 1] && array[i] > array[i - 1]) {
//            if (array[i] < min) min = array[i]
//        }
//    }
//    if(min == Int.MIN_VALUE) min = 0
//
//    println(min)

//    val n = input.nextInt()
//    var max = Int.MIN_VALUE
//    val array = IntArray(n) { input.nextInt() }
//    for (i in 1 until n - 1) {
//        if (!(array[i] < array[i + 1] && array[i] < array[i - 1]) && (array[i] > array[i + 1] && array[i] > array[i - 1])) {
//            if (array[i] > max) max = array[i]
//        }
//    }
//    if(max == Int.MIN_VALUE) max = 0
//
//    println(max)

//    val n = input.nextInt()
//    var count = 0
//    val array = IntArray(n){input.nextInt()}
//    for (i in 1 until n - 1) {
//        if (array[i] < array[i + 1] && array[i] >= array[i - 1]) {
//            print("$i ")
//            count++
//        }
//    }
//    println(count)

//    val n = input.nextInt()
//    var count = 0
//    val array = IntArray(n){input.nextInt()}
//    for (i in 1 until n - 1) {
//        if (array[i] > array[i + 1] && array[i] <= array[i - 1]) {
//            print("$i ")
//            count++
//        }
//    }
//    println(count)

//    val n = input.nextInt()
//    var count = 0
//    val array = IntArray(n){input.nextInt()}
//    var inc = 0
//    var dec = 0
//    for(i in 0 until n - 1){
//        if(array[i] < array[i + 1]){
//            if(dec > 0) {
//                count++
//                dec = 0
//            }
//            inc++
//        } else if(array[i] > array[i + 1]){
//            if(inc > 0) {
//                count++
//                inc = 0
//            }
//            dec++
//        }
//    }
//    if(inc > 0 || dec > 0) count++
//
//    println(count)

//    val n = input.nextInt()
//    val r = input.nextInt()
//    val array = IntArray(n){input.nextInt()}
//    var close = 0
//    var l = Int.MAX_VALUE
//    for (i in 0 until n - 1) {
//        val x = abs(r - array[i])
//        if (x < l) {
//            l = x
//            close = array[i]
//        }
//    }
//    println(close)

//    val n = input.nextInt()
//    val array = IntArray(n){input.nextInt()}
//    var max = array[0] + array[1]
//    var orn = 0
//    for (i in 1 until n - 1) {
//        val x = array[i] + array[i+1]
//        if (x > max) {
//            max = x
//            orn = i
//        }
//    }
//    println("${array[orn]}  ${array[orn+1]}")

//    val n = input.nextInt()
//    val r = input.nextInt()
//    val array = IntArray(n){input.nextInt()}
//    var max = abs(array[0] + array[1])
//    var close = 0
//    for (i in 1 until n - 1) {
//        val x = abs(array[i] + array[i+1] - r)
//        if (x > max) {
//            max = x
//            close = i
//        }
//    }
//    println("${array[close]}  ${array[close+1]}")

//    val n = input.nextInt()
//    val array = IntArray(n){input.nextInt()}
//    var count = 1
//    for (i in 1 until n) {
//        if (array[i] != array[i-1]) {
//            count++
//        }
//    }
//    println(count)

//    val n = input.nextInt()
//    val array = IntArray(n){input.nextInt()}
//    for (i in 0 until n - 1) {
//        for (j in i + 1 until n) {
//            if (array[i] == array[j]) {
//                println("$i $j")
//                return
//            }
//        }
//    }

//    val n = input.nextInt()
//    val array = IntArray(n){input.nextInt()}
//    var min = abs(array[0] + array[1])
//    var orn = 0
//    for (i in 1 until n - 1) {
//        val x = abs(array[i] + array[i+1])
//        if (x < min) {
//            min = x
//            orn = i
//        }
//    }
//    println("${array[orn]}  ${array[orn+1]}")

//    val n = input.nextInt()
//    val r = input.nextInt()
//    val array = IntArray(n){input.nextInt()}
//    var min = Int.MAX_VALUE
//    var i1 = 0
//    var i2 = 0
//    for (i in 0 until n - 1) {
//        for (j in i + 1 until n) {
//            val x = abs(r - (array[i] + array[j]))
//            if(x < min) {
//                min = x
//                i1 = i
//                i2 = j
//            }
//        }
//    }
//    println("${array[i1]}  ${array[i2]}")

//    val n = input.nextInt()
//    val array = IntArray(n){input.nextInt()}
//    var count = 0
//    for (i in 0 until n) {
//        var ten = 0
//        for (j in 0 until i) {
//            if (array[i] == array[j]) {
//                ten++
//            }
//            if (ten == 0) {
//                count++
//            }
//        }
//    }
//    println(count)

//    val n = input.nextInt()
//    val array = IntArray(n){input.nextInt()}
//    var maxcount = 1
//    for (i in 0 until n - 1) {
//        var count = 1
//        for (j in i + 1 until n) {
//            if (array[i] != array[i - 1]) {
//                count++
//            }
//        }
//        if (count > maxcount) {
//            maxcount = count
//        }
//    }
//    println(maxcount)

//    val n = input.nextInt()
//    val array = IntArray(n){input.nextInt()}
//    var k = 0
//    for (i in 0 until n){
//        if (array[i] < 1 || array[i] > n){
//            k = i
//            break
//        }
//        for (j in i + 1 until n) {
//            if (array[i] == array[j]){
//                k = j
//                break
//            }
//        }
//    }
//    println(k)

//    val n = input.nextInt() 50
//    val array = IntArray(n){input.nextInt()}
//    var count = 0
//    for (i in 1 until n){
//       if(array[i] < array[i - 1]) count++
//    }
//    println(count)

//    val n = input.nextInt()
//    var k = IntArray(n){input.nextInt()}
//    var d = IntArray(n){input.nextInt()}
//
//    for(i in 0 until n){
//        val a = k[i]
//        k[i] = d[i]
//        d[i] = a
//    }
//    for(i in k) print("$i ")
//    println()
//    for(i in d) print("$i ")

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    var b = IntArray(n)
//
//    for(i in 0 until n){
//        val c = a[i]*2
//        val d = a[i]/2
//        if (a[i] < 5) {
//            b[i] = c
//        } else {
//            b[i] = d
//        }
//    }
//    for(i in a) print("$i ")
//    println()
//    for(i in b) print("$i ")

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    var b = IntArray(n){input.nextInt()}
//    var c = IntArray(n)
//
//    for(i in 0 until n){
//        if (a[i] < b[i]) {
//            c[i] = b[i]
//        } else {
//            c[i] = a[i]
//        }
//    }
//    for(i in a) print("$i ")
//    println()
//    for(i in b) print("$i ")
//    println()
//    for(i in c) print("$i ")

//    val n = input.nextInt()
//    var a = IntArray(n)
//    var r = 0
//    for (i in 0 until n) {
//        a[i] = input.nextInt()
//        if (a[i] % 2 == 0) {
//            r++
//        }
//    }
//    var b = IntArray(r)
//    var j = 0
//    for(i in 0 until n){
//        if(a[i] % 2 == 0){
//            b[j++] = a[i]
//        }
//    }
//    println(r)
//    for (i in b) print("$i ")

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    var r = 0
//    for (i in 1 until n step 2) {
//        r++
//    }
//    var b = IntArray(r)
//    var j = 0
//    for(i in 1 until n step 2){
//        b[j++] = a[i]
//    }
//    println(r)
//    for (i in b) print("$i ")

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    var r = 0
//    for (i in 3 until n step 3) {
//        r++
//    }
//    var b = IntArray(r)
//    var j = 0
//    for(i in 3 until n step 3){
//        b[j++] = a[i]
//    }
//    println(r)
//    for (i in b) print("$i ")

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    var b = IntArray(n)
//    var j = 0
//    for(i in 0 until n step 2){
//        b[j++] = a[i]
//    }
//    for(i in 1 until n step 2){
//        b[j++] = a[i]
//    }
//    for (i in b) print("$i ")

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    var b = IntArray(n)
//    var j = 0
//    var summ = 0
//    for(i in 0 until n){
//        summ += a[i]
//        b[j++] += summ
//    }
//    for (i in b) print("$i ")

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    var b = DoubleArray(n)
//    var j = 0
//    var summ = 0
//    var count = 0
//    for(i in 0 until n){
//        summ += a[i]
//        count++
//        b[j++] = summ / count.toDouble()
//    }
//    for (i in b) print("$i ")

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    var b = IntArray(n)
//    var j = 0
//    var summ = 0
//    for(i in n - 1 downTo 0){
//        summ += a[i]
//        b[j++] += summ
//    }
//    for (i in b) print("$i ")

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    var b = DoubleArray(n)
//    var j = 0
//    var summ = 0
//    var count = 0
//    for(i in n - 1 downTo 0){
//        summ += a[i]
//        count++
//        b[j++] = summ / count.toDouble()
//    }
//    for (i in b) print("$i ")

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    var rb = 0
//    var rc = 0
//    for (i in 0 until n) {
//        if(a[i] > 0) {
//            rb++
//        } else if(a[i] < 0) {
//            rc++
//        }
//    }
//    var b = IntArray(rb)
//    var j = 0
//    for(i in 0 until n){
//        if(a[i] > 0) {
//            b[j++] = a[i]
//        }
//    }
//    var c = IntArray(rc)
//    var k = 0
//    for(i in 0 until n){
//        if(a[i] < 0) {
//            c[k++] = a[i]
//        }
//    }
//    println(rb)
//    for (i in b) print("$i ")
//    println(rc)
//    for (i in c) print("$i ")

//    val n = 5
//    var a = IntArray(n){input.nextInt()}
//    var b = IntArray(n){input.nextInt()}
//    val rc = 10
//    var c = IntArray(rc)
//    for(i in 0 until n){
//        c[i] = a[i]
//        c[i + 5] = b[i]
//    }
//    c.sort()
//    for (i in c) print("$i ")

//    val n = input.nextInt() 64
//    var a = IntArray(n){input.nextInt()}
//    var b = IntArray(n){input.nextInt()}
//    var c = IntArray(n){input.nextInt()}
//    var d = IntArray(n*3)
//    for(i in 0 until n){
//        d[i] = a[i]
//        d[i + n] = b[i]
//        d[i + n + n] = c[i]
//    }
//    c.sortDescending()
//    for (i in d) print("$i ")

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    var k = input.nextInt()
//    for(i in 0 until n){
//        a[i] += a[k]
//    }
//    for (i in a) print("$i ")

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    var chet = 1
//    for(i in 0 until n){
//        if(a[i] % 2 == 0) {
//            chet = a[i]
//            break
//        }
//    }
//    if(chet % 2 == 0){
//        for(i in 0 until n){
//            if(a[i] % 2 == 0) {
//                a[i] += chet
//            }
//        }
//    }
//    for (i in a) print("$i ")

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    var nechet = 0
//    for(i in n - 1 downTo 0){
//        if(a[i] % 2 == 1) {
//            nechet = a[i]
//            break
//        }
//    }
//    if(nechet % 2 == 1){
//        for(i in 0 until n){
//            if(a[i] % 2 == 1) {
//                a[i] += nechet
//            }
//        }
//    }
//    for (i in a) print("$i ")

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    var maxin = 0
//    var minin = 0
//    for(i in 1 until n){
//        if(a[i] < minin) {
//            minin = i
//        }
//        if(a[i] > maxin) {
//            maxin = i
//        }
//    }
//    for(i in 0 until n){
//        val c = a[minin]
//        a[minin] = a[maxin]
//        a[maxin] = c
//    }
//    for (i in a) print("$i ")

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    for(i in 0 until n step 2){
//        val c = a[i]
//        a[i] = a[i + 1]
//        a[i + 1] = c
//    }
//    for (i in a) print("$i ")

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    for(i in 0 until n/2){
//        val c = a[i]
//        a[i] = a[i + n/2]
//        a[i + n/2] = c
//    }
//    for (i in a) print("$i ")

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    for(i in 0 until n/2){
//        val c = a[i]
//        a[i] = a[n - 1 - i]
//        a[n - 1 - i] = c
//    }
//    for (i in a) print("$i ")

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    val k = input.nextInt()
//    val l = input.nextInt()
//    for(i in 0 until (l - k + 1)/2){
//        a[k + i] = a[l - i].also { a[l - i] = a[k + i]}
//    }
//    println(a.joinToString())

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    val k = input.nextInt()
//    val l = input.nextInt()
//    val kt = k + 1
//    val lt = l - 1
//    for(i in 0 until (lt - kt + 1)/2){
//        a[kt + i] = a[lt - i].also { a[lt - i] = a[kt + i]}
//    }
//    println(a.joinToString())

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    var s = 0
//    var o = 0
//    var maxin = 0
//    var minin = 0
//    for(i in 1 until n){
//        if(a[i] < a[minin]) {
//            minin = i
//        }
//        if(a[i] > a[maxin]) {
//            maxin = i
//        }
//    }
//    if(maxin > minin){
//        o = maxin
//        s = minin
//    } else {
//        o = minin
//        s = maxin
//    }
//    for(i in s+1 until o){
//        a[i] = 0
//    }
//    println(a.joinToString())

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    for(i in 1 until n - 1){
//        if(a[i] > a[i - 1] && a[i] > a[i + 1]){
//            a[i] = 0
//        }
//    }
//    println(a.joinToString())

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    for(i in 1 until n - 1){
//        if(a[i] < a[i - 1] && a[i] < a[i + 1]){
//            a[i] = a[i] * a[i]
//        }
//    }
//    println(a.joinToString())

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    for(i in 1 until n - 1){
//        val sum = a[i] + a[i-1] + a[i+1]
//        a[i] = sum/3
//    }
//    println(a.joinToString())

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    for(i in n - 1 downTo 1){
//        a[i] = a[i - 1]
//    }
//    a[0] = 0
//    println(a.joinToString())

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    for(i in 0 until n - 1){
//        a[i] = a[i + 1]
//    }
//    a[n - 1] = 0
//    println(a.joinToString())

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    val k = input.nextInt()
//    for(i in n - 1 downTo k){
//        a[i] = a[i - k]
//    }
//    for(j in 0 until k){
//        a[j] = 0
//    }
//    println(a.joinToString())

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    val k = input.nextInt()
//    for(i in k until n - 1){
//        a[i] = a[i + k]
//    }
//    for(j in k until n - k){
//        a[j] = 0
//    }
//    println(a.joinToString())

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    val last = a.last()
//    for(i in n - 1 downTo 1){
//        a[i] = a[i - 1]
//    }
//    a[0] = last
//    println(a.joinToString())

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    val first = a.first()
//    for(i in 0 until n - 1){
//        a[i] = a[i + 1]
//    }
//    a[n - 1] = first
//    println(a.joinToString())

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    val k = input.nextInt()
//    var help = IntArray(k)
//    for(l in 0 until k){
//        help[l] = a[n - k + l]
//    }
//    for(i in n - 1 downTo k){
//        a[i] = a[i - k]
//    }
//    for(j in 0 until k){
//        a[j] = help[j]
//    }
//    println(a.joinToString())

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    val k = input.nextInt()
//    var help = IntArray(k)
//    for(l in 0 until k){
//        help[l] = a[l]
//    }
//    for(i in 0 until n - k){
//        a[i] = a[i + k]
//    }
//    for(j in 0 until k){
//        a[n - k + j] = help[j]
//    }
//    println(a.joinToString())

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    var count = 0
//    val first = a.first()
//    for(i in 1 until n - 1){
//        if(a[i] < first && first < a[i + 1]){
//            count = i
//            break
//        }
//        if (i + 1 == n - 1 && first > a[n - 1]){
//            count = n - 1
//        }
//    }
//    for(i in 1 .. count){
//        a[i - 1] = a[i]
//    }
//    a[count] = first
//    println(a.joinToString())

//    val n = input.nextInt()
//    var a = IntArray(n){input.nextInt()}
//    var count = 0
//    val last = a.last()
//    for(i in n - 2 downTo 0){
//        if(a[i] > last){
//            a[i+1] = a[i]
//        } else {
//            count = i + 1
//            break
//        }
//        if (i == 0){
//            count = 0
//        }
//    }
//    a[count] = last
//    println(a.joinToString())

//    val a = IntArray(10)
//    val ozgeriwshiArray = mutableListOf(100, 23, 45)
//    ozgeriwshiArray.add(6)
//    println(ozgeriwshiArray)
//
//    ozgeriwshiArray.add(0, 5)
//    println(ozgeriwshiArray)
//
//    ozgeriwshiArray.remove(6)
//    ozgeriwshiArray.removeAt(1)
//    println(ozgeriwshiArray)
}