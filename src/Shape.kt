// interface
interface Dimensionable {
    fun getArea(): Double
    fun printDimensions()
}

// abstract base class
abstract class Shape(val name: String) : Dimensionable {
    override fun getArea(): Double {
        return 0.0
    }
}

// Square
class Square(name: String) : Shape(name) {
    private var length: Double = 0.0
    private var height: Double = 0.0

    fun setDimensions(length: Double, height: Double) {
        this.length = length
        this.height = height
    }

    override fun printDimensions() {
        println("$name with length = $length and height = $height")
    }

    override fun getArea(): Double {
        return length * height
    }
}

// Circle
class Circle(name: String) : Shape(name) {
    private var radius: Double = 0.0

    fun setDimensions(radius: Double) {
        this.radius = radius
    }

    override fun printDimensions() {
        println("$name with radius = $radius")
    }

    override fun getArea(): Double {
        return Math.PI * radius * radius
    }
}

// Triangle
open class Triangle(name: String) : Shape(name) {
    private var a: Double = 0.0
    private var b: Double = 0.0
    private var c: Double = 0.0

    fun setDimensions(a: Double, b: Double, c: Double) {
        this.a = a
        this.b = b
        this.c = c
    }

    override fun printDimensions() {
        println("$name with sides = $a, $b, $c")
    }

    override fun getArea(): Double {
        val s = (a + b + c) / 2.0
        return Math.sqrt(s * (s - a) * (s - b) * (s - c))
    }
}

// EquilateralTriangle
class EquilateralTriangle(name: String) : Triangle(name) {
    private var side: Double = 0.0

    fun setDimensions(side: Double) {
        this.side = side
        super.setDimensions(side, side, side) // reuse Triangle's formula
    }

    override fun printDimensions() {
        println("$name with side = $side")
    }
}
