fun main() {
    // create one instance of each class (stored as Shape)
    val shapes: List<Shape> = listOf(
        Square("Square"),
        Circle("Circle"),
        Triangle("Triangle"),
        EquilateralTriangle("Equilateral Triangle")
    )

    // pprompt user for input and set dimensions
    for (shape in shapes) {
        when (shape) {
            is Square -> {
                print("Enter length for Square: ")
                val length = readLine()!!.toDouble()
                print("Enter height for Square: ")
                val height = readLine()!!.toDouble()
                shape.setDimensions(length, height)
            }
            is Circle -> {
                print("Enter radius for Circle: ")
                val radius = readLine()!!.toDouble()
                shape.setDimensions(radius)
            }
            is Triangle -> {
                // skip EquilateralTriangle here, handle below
                if (shape is EquilateralTriangle) {
                    print("Enter side length for Equilateral Triangle: ")
                    val side = readLine()!!.toDouble()
                    shape.setDimensions(side)
                } else {
                    print("Enter side a for Triangle: ")
                    val a = readLine()!!.toDouble()
                    print("Enter side b for Triangle: ")
                    val b = readLine()!!.toDouble()
                    print("Enter side c for Triangle: ")
                    val c = readLine()!!.toDouble()
                    shape.setDimensions(a, b, c)
                }
            }
        }
    }

    println("\n=== Shape Details ===")
    for (shape in shapes) {
        println("\nShape: ${shape.name}")
        shape.printDimensions()
        println("Area = ${shape.getArea()}")
    }
}
