class phone {
    var brand: String = ""
    private var cost: Double = 1000.0

    fun call(){
        println("Calling")
    }
}

fun main(){
    val samsung = phone()
    samsung.brand = "Samsung"
}