import java.io.File

class Day3 {
    fun runA(inputFile: String) {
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
        println(totalSquares)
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
        for (n in iCol+1..forest[iRow].size) {
            val delta = n-iCol
            if (iRow+delta < forest[iRow].size &&
                iCol+delta < forest[iCol].size &&
                isTree(forest[iRow][n]) == true &&
                isTree(forest[iRow+delta][n]) == true &&
                isTree(forest[iRow+delta][iCol]) == true) {
            squares++
            }
        }
    return squares
    }
}

fun main() {
    val inputFile = "2026/res/day3.txt"
    Day3().runA(inputFile)
    //Day3().runB(inputFile)
}