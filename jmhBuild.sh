sbt "reload" "clean" "compile" "Jmh/clean" "Jmh/compile" "Jmh/assembly"
export JAR=target/scala-3.3.6/esJmh-assembly-0.1.0-SNAPSHOT.jar
ls $JAR

#hotspot/graal
java -cp "$JAR" org.openjdk.jmh.Main "bench.ArrayBench.*" -f 0 -wi 3 -i 5

#vanilla
$ESPRESSO -cp "$JAR" org.openjdk.jmh.Main "bench.ArrayBench.*" -f 0 -wi 3 -i 5