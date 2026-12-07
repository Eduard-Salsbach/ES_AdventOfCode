import java.io.File

class Day3 {
    fun runA(inputFile: String) : Int{
        var totalSquares = 0
        val forest: Array<CharArray> =
            File(inputFile).useLines { lines -> lines.map { it.toCharArray() }.toList().toTypedArray() }
        for ((iRow, row) in forest.withIndex()) {
            for ((iCol, char) in row.withIndex()) {
                if (isTree(char) == true) {
                    val squares = calculateTreeSquares(forest, iRow, iCol)
                    totalSquares += squares
                }

            }
        }
        return totalSquares
    }

    fun runB(inputFile: String) :Int {
        var totalSquares = 0
        val forest: Array<CharArray> =
            File(inputFile).useLines { lines -> lines.map { it.toCharArray() }.toList().toTypedArray() }
        for ((iRow, row) in forest.withIndex()) {
            for ((iCol, char) in row.withIndex()) {
                if (isTree(char) == true) {
                    val squares = calculateTreeSquaresRotated(forest, iRow, iCol)
                    totalSquares += squares
                }

            }
        }
        return totalSquares
    }

    private fun isTree(char: Char): Boolean? {
        return when (char) {
            '#' -> {
                true
            }

            '.' -> {
                false
            }

            else -> null
        }
    }

    private fun calculateTreeSquares(forest: Array<CharArray>, iRow: Int, iCol: Int): Int {
        var squares = 0
        for (n in iCol + 1..forest[iRow].size) {
            val delta = n - iCol
            if (iRow + delta < forest.size &&
                iCol + delta < forest[iRow].size &&
                isTree(forest[iRow][n]) == true &&
                isTree(forest[iRow + delta][n]) == true &&
                isTree(forest[iRow + delta][iCol]) == true
            ) {
                squares++
            }
        }
        return squares
    }

    private fun calculateTreeSquaresRotated(forest: Array<CharArray>, iRow: Int, iCol: Int): Int {
        var squares = 0
        for (iy in iRow + 1..forest.size) { // iRow and iCol are the coordinates of corner A
            for (ix in iCol + 1..forest[iRow].size) {
                if (checkOutOfBounds(iy,ix)) {continue}
                if (isTree(forest[iy][ix]) == true) { // This is the corner B if a tree
                    val deltaArray: Array<Int> = arrayOf(
                        iy - iRow,
                        ix - iCol
                    )  //when we have the vector from Tree A to Tree B, we need to find and check if C and D are a tree or not. also we need to first check if the coordinates are not out of bounds
                    val cy = iy + deltaArray[1]
                    val cx = ix - deltaArray[0]
                    val dy = iRow + deltaArray[1]
                    val dx = iCol - deltaArray[0]
                    if (checkOutOfBounds(cy,cx) || checkOutOfBounds(dy,dx)) {continue}
                    val isCTree: Boolean? = isTree(forest[cy][cx]) // go from B to C
                    val isDTree: Boolean? =
                        isTree(forest[dy][dx])  // go from A to D
                    if (isCTree == true && isDTree == true) {
                        squares++
                    }

                }
            }
        }
        return squares
    }
    private fun checkOutOfBounds(y:Int, x: Int): Boolean {
        return y !in 0..140|| x !in 0..140
    }
}

fun main() {
    val inputFile = "2026/res/day3.txt"
    val straightSquares = Day3().runA(inputFile)
    println(straightSquares)
    val rotatedSquares = Day3().runB(inputFile)
    val allSquares = rotatedSquares + straightSquares
    println(allSquares)
}