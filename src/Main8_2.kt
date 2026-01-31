import java.io.File
import kotlin.io.forEachLine

fun main() {
    var answer = 0L
    val points = mutableListOf<Point3D>()
    File("src/input8.txt").forEachLine { row ->
        val (x,y,z) = row.split(",")
        points += Point3D(x.toInt(),y.toInt(),z.toInt())
    }

    val uf = UnionFind(points.size)

    val pairPoints = mutableListOf<PairPoint3D>()
    for (i in 0..points.size-1) {
        for (j in i+1..points.size-1) {
            if (i == j) continue
            val p1 = points[i]
            val p2 = points[j]
            pairPoints += PairPoint3D(
                index1 = i,
                index2 = j,
                dist = p1.dist(p2)
            )
        }
    }

    pairPoints.sortWith (compareBy { it.dist } )

    var last1 = Point3D(1,1,1)
    var last2 = Point3D(1,1,1)
    for (pair in pairPoints) {
        val (i,j) = pair
        if (uf.connected(i, j)) continue
        uf.union(i,j)
        last1 = points[i]
        last2 = points[j]
    }

    println("connectedCount=${uf.connectedCount()}, last1=$last1, last2=$last2, answer=${last1.x.toLong() * last2.x}")
}
