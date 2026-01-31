import java.io.File
import kotlin.io.forEachLine

data class Point3D(
    val x: Int,
    val y: Int,
    val z: Int,
) {
    fun dist(other: Point3D): Long {
        val dx = (x - other.x).toLong()
        val dy = (y - other.y).toLong()
        val dz = (z - other.z).toLong()
        return dx*dx + dy*dy + dz*dz
    }
}

data class PairPoint3D(
    val index1: Int,
    val index2: Int,
    val dist: Long,
)

class UnionFind {
    private val n: Int
    private val root: IntArray
    private val rank: IntArray
    private var connectedCount = 0

    constructor(size: Int) {
        n = size
        connectedCount = n
        root = (0..n-1).toList().toIntArray()
        rank = IntArray(n) { 1 }
    }

    fun connected(x: Int, y: Int): Boolean {
        return find(x) == find(y)
    }

    fun find(x: Int): Int {
        if (x == root[x]) {
            return x
        }
        root[x] = find(root[x])
        return root[x]
    }

    fun union(x: Int, y: Int) {
        val rootX = find(x)
        val rootY = find(y)

        if (rootX == rootY) {
            return
        }

        if (rank[rootX] < rank[rootY]) {
            root[rootX] = rootY
        } else if (rank[rootY] < rank[rootX]) {
            root[rootY] = rootX
        } else {
            root[rootY] = rootX
            rank[rootX]++
        }
        connectedCount--
    }

    fun connectedCount(): Int {
        return connectedCount
    }
}

fun main() {
    var answer = 0L
    val points = mutableListOf<Point3D>()
    File("src/input8.txt").forEachLine { row ->
        val (x,y,z) = row.split(",")
        points += Point3D(x.toInt(),y.toInt(),z.toInt())
    }

    val uf = UnionFind(points.size)
    var attemps = 1000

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

    for (pair in pairPoints) {
        val (i,j) = pair
        if (attemps == 0) break
        attemps--
        if (uf.connected(i, j)) continue
        uf.union(i,j)
    }

    val size = mutableMapOf<Int, Int>()
    for (i in 0..points.size-1) {
        val root = uf.find(i)
        size[root] = size.getOrPut(root) { 0 }.plus(1)
    }

    answer = size.toList()
        .sortedByDescending { it.second }
        .take(3)
        .map {
            print("$it,")
            println()
            it
        }
        .fold(1) { acc, pair ->
            acc * pair.second
        }

    println("connectedCount=${uf.connectedCount()}, answer=$answer")
}
