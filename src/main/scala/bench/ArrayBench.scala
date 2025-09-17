package bench

import java.util.concurrent.TimeUnit
import org.openjdk.jmh.annotations.*
import org.openjdk.jmh.infra.Blackhole
import bcGen.ArrayTestLib

@BenchmarkMode(Array(Mode.Throughput))
@OutputTimeUnit(TimeUnit.SECONDS)
@State(Scope.Thread)
class ArrayBench {
  @Param(Array("10000"))
  var n: Int = _

  private var srcI: Array[Int] = _
  private var dstI: Array[Int] = _

  @Setup(Level.Trial)
  def setup(): Unit = {
    println(s"vm=${System.getProperty("java.vm.name")} home=${System.getProperty("java.home")}")
    srcI = Array.tabulate(n)(i => i)
    dstI = Array.fill(n)(0)
  }
  @Benchmark
  def copyInts(bh: Blackhole): Unit = {
    ArrayTestLib.copy(srcI, dstI)
    bh.consume(dstI((n - 1) & 7))
  }
  
}
