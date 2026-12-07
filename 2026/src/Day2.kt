import java.util.concurrent.ConcurrentHashMap

class Day2 {
    fun runA(file: String) {
        val instructions = AOCFileReader().getReader(file).use { it.readLines() }[0]
        val waypointPattern = "roygbv"
        println(findDistance(waypointPattern, instructions))
    }

    fun runB(file: String){
        val instructions = AOCFileReader().getReader(file).use { it.readLines() }[0]
        val waypointPattern = "roygbv"
        val colorOccurrences = ConcurrentHashMap<Char, Int>()
        for (waypoint in waypointPattern){
            val count =instructions.count { it == waypoint}
            colorOccurrences[waypoint] = count
        }
        val bestOrder = "rvbgyo"
        var newInstruction= ""
        for (char in bestOrder) {
            val aString = char.toString().repeat(colorOccurrences[char]!!)
            newInstruction+=aString
        }
        println(findDistance(waypointPattern,newInstruction))
    }

    fun findDistance(waypointPattern: String, instructions: String) : Int {
        var currentPos = 0
        var currentIndex = 0
        val length = waypointPattern.length

        for (instruction in instructions) {
          val index = waypointPattern.indexOf(instruction)
            if (index == -1) {
                continue
            }
            else if (index == currentIndex) {
                currentPos+= length
            }
            else {
            currentPos+= (index - currentIndex + length) % length
                currentIndex=index
            }
        }
        return currentPos
    }
}
fun main() {
    val day2file = "2026/res/day2.txt"
    Day2().runA(day2file)
    Day2().runB(day2file)
}
