import java.io.File
import java.util.concurrent.ConcurrentHashMap

val result = ConcurrentHashMap<Int,ArrayList<Int>>()
val inventory = ConcurrentHashMap<Int,Int>()
    val stream = File("C:\\Users\\esals\\IdeaProjects\\AdventofCode\\res\\AdventofCode1.txt").inputStream()
    val reader= stream.bufferedReader()
reader.forEachLine {line -> inventory.merge(line.toInt(),1,Int::plus) }
for((key,value) in inventory){
    if (!result.containsKey(value)) {result[value]=arrayListOf<Int>(key)}
    else {result[value]!!.add(key)}
}
println(result)
