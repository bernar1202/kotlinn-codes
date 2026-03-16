open class golden {
    var owner: String = "Serik Purxanov"
    var gold: Double = 10.5
    fun makingRing(){
        println("We are making rings")
    }
}

class Cartier: golden() {
    fun makingEarings(){
        println("We are making earings")
    }
}

fun main(){
    val g = golden()
    g.makingRing()
    val c = Cartier()
    c.makingEarings()
}