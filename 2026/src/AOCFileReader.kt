import java.io.BufferedReader
import java.io.File

class AOCFileReader {
    fun getReader(filename: String): BufferedReader {
        val stream = File(filename).inputStream()
        val reader= stream.bufferedReader()
        return reader
    }
}