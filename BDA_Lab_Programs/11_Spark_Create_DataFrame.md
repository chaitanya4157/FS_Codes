# Experiment 11 - Java Spark DataFrame creation and display

## Create students.csv (Linux terminal)
```bash
cat > students.csv <<'EOF'
id,name,department,marks
1,Ravi,CSE,85
2,Sita,IT,65
3,Arun,CSE,90
4,Meena,ECE,75
5,Kiran,IT,95
EOF
hdfs dfs -mkdir -p /user/student/sparkdata
hdfs dfs -put students.csv /user/student/sparkdata/
hdfs dfs -cat /user/student/sparkdata/students.csv
```

## CreateDataFrame.java
```java
import org.apache.spark.sql.SparkSession;
import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Row;

public class CreateDataFrame {
    public static void main(String[] args) {
        SparkSession spark = SparkSession.builder()
                .appName("CreateDataFrame")
                .getOrCreate();

        Dataset<Row> df = spark.read()
                .option("header", "true")
                .option("inferSchema", "true")
                .csv("hdfs://KMIT-NameNode:9000/user/student/sparkdata/students.csv");

        System.out.println("Student DataFrame:");
        df.show();
        System.out.println("DataFrame Schema:");
        df.printSchema();
        spark.stop();
    }
}
```

## Compile, package and run
```bash
mkdir -p classes
javac -cp "$SPARK_HOME/jars/*" -d classes CreateDataFrame.java
jar -cvf CreateDataFrame.jar -C classes .
spark-submit --class CreateDataFrame --master 'local[*]' CreateDataFrame.jar
```
