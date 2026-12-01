import kotlin.math.sqrt

// Задача 11.1, Вариант 10
// Базовый уровень
open class Triangle(val a: Double, val b: Double) {
    override fun toString(): String = "Треугольник: a=$a, b=$b"
    fun hypotenuse(): Double = sqrt(a * a + b * b)
}

// Задача 11.2, Вариант 10
class RightPrism(a: Double, b: Double, val h: Double) : Triangle(a, b) {
    fun totalEdgeLength(): Double {
        val c = hypotenuse()
        return 2.0 * (a + b + c) + 3.0 * h
    }
    override fun toString(): String = "${super.toString()}, h=$h"
}

// Задача 11.3, Вариант 10
open class Programmer(val name: String, val programs: Int, val languages: Int) {
    open fun quality(): Double = programs.toDouble() * languages
    override fun toString(): String = "$name, программ=$programs, языков=$languages, Q=${quality()}"
}

class GoodProgrammer(
    name: String, programs: Int, languages: Int, val correctPrograms: Int
) : Programmer(name, programs, languages) {
    override fun quality(): Double {
        val Q = super.quality()
        return Q * correctPrograms.toDouble() / programs
    }
    override fun toString(): String = "${super.toString()}, P=$correctPrograms, Qp=${quality()}"
}

fun main() {
    val t = Triangle(3.0, 4.0)
    println("11.1: ${t} -> гипотенуза ${t.hypotenuse()}")

    val p = RightPrism(3.0, 4.0, 10.0)
    println("11.2: ${p} -> сумма ребер ${p.totalEdgeLength()}")

    val pr = Programmer("Иванов", 10, 3)
    println("11.3: ${pr}")
    val gp = GoodProgrammer("Иванов", 10, 3, 7)
    println("11.3: ${gp}")
}