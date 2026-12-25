# Experiment 12 - Java Spark DataFrame filtering

Use the same `students.csv` file and HDFS location from Experiment 11.

## FilterDataFrame.java
```java
import org.apache.spark.sql.SparkSession;
import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;
import static org.apache.spark.sql.functions.col;

public class FilterDataFrame {
    public static void main(String[] args) {
        SparkSession spark = SparkSession.builder()
                .appName("FilterDataFrame")
                .getOrCreate();

        Dataset<Row> df = spark.read()
                .option("header", "true")
                .option("inferSchema", "true")
                .csv("hdfs://KMIT-NameNode:9000/user/student/sparkdata/students.csv");

        System.out.println("Original DataFrame:");
        df.show();

        Dataset<Row> filteredDF = df.filter(col("marks").gt(75));
        System.out.println("Students scoring more than 75:");
        filteredDF.show();

        spark.stop();
    }
}
```

## Compile, package and run
```bash
mkdir -p filterclasses
javac -cp "$SPARK_HOME/jars/*" -d filterclasses FilterDataFrame.java
jar -cvf FilterDataFrame.jar -C filterclasses .
jar -tf FilterDataFrame.jar
spark-submit --class FilterDataFrame --master 'local[*]' FilterDataFrame.jar
```

Expected filtered rows: Ravi (85), Arun (90), Kiran (95).
