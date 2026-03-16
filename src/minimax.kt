import java.util.Scanner

fun main () {
    val input = Scanner(System.`in`)
//    println("N =")
//    val n = input.nextInt()
//
//    var min = Int.MAX_VALUE
//    var max = Int.MIN_VALUE
//    repeat(input.nextInt()){
//        println(it)
//        val x = input.nextInt()
//        if(x < min) min = x
//        if(x > max) max = x
//    }
//
//    println("${min/max}")

//    println("N =")
//    val n = input.nextInt()
//    println("A =")
//    val a = input.nextInt()
//    println("B =")
//    val b = input.nextInt()
//
//    var min = Int.MAX_VALUE
//    var max = Int.MIN_VALUE
//    val s = a*b
//    repeat(input.nextInt()){
//        println(it)
//        if(s < min) min = s
//        if(s > max) max = s
//    }
//    println(min)

//    println("N =")
//    val n = input.nextInt()
//    println("A =")
//    val a = input.nextInt()
//    println("B =")
//    val b = input.nextInt()
//
//    var min = Int.MAX_VALUE
//    var max = Int.MIN_VALUE
//    val p = (a+b)*2
//    repeat(input.nextInt()){
//        println(it)
//        if(p < min) min = p
//        if(p > max) max = p
//    }
//    println(min)

//    println("N =")
//    val n = input.nextInt()
//    var min = Int.MAX_VALUE
//    var minIndex = 0
//
//    for(i in 1 .. n){
//        val x = input.nextInt()
//        if(x < min) {
//            min = x
//            minIndex = i
//        }
//    }
//    println(minIndex)

//    println("N =")
//    val n = input.nextInt()
//    var min = Int.MAX_VALUE
//    var max = Int.MIN_VALUE
//    var maxIndex = 0
//    for(i in 1 .. n){
//        println("m =")
//        val m = input.nextInt()
//        println("v =")
//        val v = input.nextInt()
//        val p = m/v
//        if(p > max) {
//            max = p
//            maxIndex = i
//        }
//    }
//    println(maxIndex)

//    println("N =")
//    val n = input.nextInt()
//    var min = Int.MAX_VALUE
//    var max = Int.MIN_VALUE
//    var maxIndex = 0
//    var minIndex = 0
//    for(i in 1 .. n){
//        val x = input.nextInt()
//        if(x >= max) {
//            max = x
//            maxIndex = i
//        }
//        if(x < min) {
//            min = x
//            minIndex = i
//        }
//    }
//    println(maxIndex)
//    println(minIndex)

//    println("N =")
//    val n = input.nextInt()
//    var min = Int.MAX_VALUE
//    var max = Int.MIN_VALUE
//    var maxIndex = 0
//    var minIndex = 0
//    for(i in 1 .. n){
//        val x = input.nextInt()
//        if(x <= min) {
//            min = x
//            minIndex = i
//        }
//        if(x > max) {
//            max = x
//            maxIndex = i
//        }
//    }
//    println(maxIndex)
//    println(minIndex)

//    println("N =")
//    val n = input.nextInt()
//    var min = Int.MAX_VALUE
//    var max = Int.MIN_VALUE
//    var minIndex1 = 0
//    var minIndex2 = 0
//    for(i in 1 .. n){
//        val x = input.nextInt()
//        if(x <= min) {
//            min = x
//            minIndex1 = i
//        }
//        if(x < min) {
//            min = x
//            minIndex2 = i
//        }
//    }
//    println(minIndex1)
//    println(minIndex2)

//    println("N =")
//    val n = input.nextInt()
//    var min = Int.MAX_VALUE
//    var max = Int.MIN_VALUE
//    var maxIndex1 = 0
//    var maxIndex2 = 0
//    for(i in 1 .. n){
//        val x = input.nextInt()
//        if(x > max) {
//            max = x
//            maxIndex1 = i
//        }
//        if(x >= max) {
//            max = x
//            maxIndex2 = i
//        }
//    }
//    println(maxIndex1)
//    println(maxIndex2)

//    println("N =")
//    val n = input.nextInt()
//    var min = Int.MAX_VALUE
//    var max = Int.MIN_VALUE
//    var maxIndex = 0
//    var minIndex = 0
//    for(i in 1 .. n){
//        val x = input.nextInt()
//        if(x > max) {
//            max = x
//            maxIndex = i
//        }
//        if(x < min) {
//            min = x
//            minIndex = i
//        }
//    }
//    if (maxIndex > minIndex) {
//        println(minIndex)
//    } else {
//        println(maxIndex)
//    }
//
//    println("N =")
//    val n = input.nextInt()
//    var min = Int.MAX_VALUE
//    var max = Int.MIN_VALUE
//    var maxIndex = 0
//    var minIndex = 0
//    for(i in 1 .. n){
//        val x = input.nextInt()
//        if(x <= min) {
//            min = x
//            minIndex = i
//        }
//        if(x >= max) {
//            max = x
//            maxIndex = i
//        }
//    }
//    if (maxIndex > minIndex) {
//        println(minIndex)
//    } else {
//        println(maxIndex)
//    }

//    println("N =")
//    val n = input.nextInt()
//    var min = Int.MAX_VALUE
//    var minIndex = 0
//
//    for(i in 1 .. n){
//        val x = input.nextInt()
//        if(min > 0 && x < min) {
//            min = x
//            minIndex = i
//        }
//    }
//    if (min > 0) {
//        println(min)
//    } else {
//        println(0)
//    }

//    println("N =")
//    val n = input.nextInt()
//    var min = Int.MAX_VALUE
//    var max = Int.MIN_VALUE
//    var maxIndex = 0
//    var minIndex = 0
//    for(i in 1 .. n){
//        val x = input.nextInt()
//        if(maxIndex % 2 == 0 && x > max) {
//            max = x
//            maxIndex = i
//        }
//    }
//    if (max % 2 == 0) {
//        println(maxIndex)
//    } else {
//        println(0)
//    }

//    println("B =")
//    val b = input.nextInt()
//    var min = Int.MAX_VALUE
//    var minIndex = 0
//
//    for(i in 1 .. 10){
//        val x = input.nextInt()
//        if(min > b && x < min) {
//            min = x
//            minIndex = i
//        }
//    }
//    if (min > b) {
//        println(min)
//        println(minIndex)
//    } else {
//        println("00")
//    }

//    println("B =")
//    val b = input.nextInt()
//    println("C =")
//    val c = input.nextInt()
//    var max = Int.MIN_VALUE
//    var maxIndex = 0
//    for(i in 1 .. 10){
//        val x = input.nextInt()
//        if(x > b && x < c && max < c) {
//            max = x
//            maxIndex = i
//        }
//    }
//    if (maxIndex != 0) {
//        println("max = $max index = $maxIndex")
//    } else {
//        println("00")
//    }

//    println("N =")
//    val n = input.nextInt()
//    var min = Int.MAX_VALUE
//    var minIndex = 0
//    for(i in 1 .. n){
//        val x = input.nextInt()
//        if(x < min) {
//            min = x
//            minIndex = i
//        }
//    }
//    println(minIndex - 1)

//    println("N =")
//    val n = input.nextInt()
//    var max = Int.MIN_VALUE
//    var maxIndex = 0
//    for(i in 1 .. n){
//        val x = input.nextInt()
//        if(x >= max) {
//            max = x
//            maxIndex = i
//        }
//    }
//    println(n - maxIndex)

//    println("N =")
//    val n = input.nextInt()
//    var max = Int.MIN_VALUE
//    var maxIndex1 = 0
//    var maxIndex2 = 0
//    for(i in 1 .. n){
//        val x = input.nextInt()
//        if(x > max) {
//            max = x
//            maxIndex2 = i
//        }
//        if(x == max) {
//            maxIndex1 = i
//        }
//    }
//    val ans = maxIndex1 - maxIndex2 - 1
//    if(ans >= 0) println(ans)
//    else println(0)

//    println("N =")
//    val n = input.nextInt()
//    var min = Int.MAX_VALUE
//    var count = 0
//    for(i in 1 .. n){
//        val x = input.nextInt()
//        if(x < min){
//            min = x
//            count = 1
//        } else if(x == min) count++
//    }
//    println(count)

//    println("N =")
//    val n = input.nextInt()
//    var min = Int.MAX_VALUE
//    var max = Int.MIN_VALUE
//    var count1 = 0
//    var count2 = 0
//    for(i in 1 .. n){
//        val x = input.nextInt()
//        if(x < min){
//            min = x
//            count1 = 1
//        } else if(x == min) count1++
//        if(x > max){
//            max = x
//            count2 = 1hhhhhhhhhh
//        } else if(x == max) count2++
//    }
//    println("min = $count1 max = $count2")

    println("N =")
    val n = input.nextInt()
    var min = Int.MAX_VALUE
    var max = Int.MIN_VALUE
    var mincount = 0
    var maxcount = 0
    var sum = 0
    for(i in 2 .. n){
        val x = input.nextInt()
        sum += x
        if(x < min){
            min = x
            mincount = 1
        } else if(x == min) mincount++
        if(x > max){
            max = x
            maxcount = 1
        } else if(x == max) maxcount++
    }
    val ans = (sum - min * mincount - max * maxcount) / (n - mincount - maxcount - 0.0)
    println(ans)

//    println("N =")
//    val n = input.nextInt()
//    var min1 = Int.MAX_VALUE
//    var min2 = Int.MAX_VALUE
//    for(i in 2 .. n){
//        val x = input.nextInt()
//        if(x < min1){
//            min2 = min1
//            min1 = x
//        } else if(x < min2) {
//            min2 = x
//        }
//
//    }
//    println("$min1 $min2")

//    println("N =")
//    val n = input.nextInt()
//    var max1 = Int.MIN_VALUE
//    var max2 = Int.MIN_VALUE
//    var max3 = Int.MIN_VALUE
//    for(i in 3 .. n){
//        val x = input.nextInt()
//        if(x > max1){
//            max3 = max2
//            max2 = max1
//            max1 = x
//        } else if(x > max2) {
//            max3 = max2
//            max2 = x
//        } else if(x > max2) {
//            max3 = x
//        }
//    }
//    println("$max1 $max2 $max3")

//    println("N =")
//    val n = input.nextInt()
//    var prev = 0
//    var maxsum = Int.MIN_VALUE
//    for(i in 1 .. n){
//        val x = input.nextInt()
//        if(i !=  1){
//            prev += x
//            if (prev > maxsum){
//                maxsum = prev
//            }
//        }
//        prev = x
//    }
//    println(maxsum)

//    println("N =")
//    val n = input.nextInt()
//    var prev = 0
//    var minpro = Int.MAX_VALUE
//    for(i in 1 .. n){
//        val x = input.nextInt()
//        if(i !=  1){
//            prev *= x
//            if (prev < minpro){
//                minpro = prev
//            }
//        }
//        prev = x
//    }
//    println(minpro)

//    println("N =")
//    val n = input.nextInt()
//    var curcount = 0
//    var maxcount = 0
//    for(i in 1 .. n){
//        val x = input.nextInt()
//        if(x % 2 == 0){
//            curcount++
//            if (curcount > maxcount){
//                maxcount = curcount
//            } else {
//                curcount = 0
//            }
//        }
//
//    }
//    println(maxcount)

//    println("N =")
//    val n = input.nextInt()
//    var prev = -1
//    var cursani = 1
//    var maxsani = 0
//    var curin = 1
//    var maxin = -1
//    for(i in 1 .. n){
//        val x = input.nextInt()
//        if (i != 1) {
//            if (x == prev) {
//                cursani++
//            } else {
//                if (cursani > maxsani) {
//                    maxsani = cursani
//                    maxin = curin
//                }
//                //reset
//                cursani = 1
//                curin = i
//            }
//
//        }
//        prev = x
//    }
//    if (cursani > maxsani) {
//        maxsani = cursani
//        maxin = curin
//    }
//
//    println("$maxsani $maxin")
}