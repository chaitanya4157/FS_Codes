# Experiment 10 - Hive Java UDFs

Compile from a directory where the Hive and Hadoop environment variables are configured.

## Program 1: StringLengthUDF.java
```java
import org.apache.hadoop.hive.ql.exec.UDF;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.io.IntWritable;

public class StringLengthUDF extends UDF {
    public IntWritable evaluate(Text input) {
        if (input == null) return null;
        return new IntWritable(input.toString().length());
    }
}
```

## Program 2: ToUpperUDF.java
```java
import org.apache.hadoop.hive.ql.exec.UDF;
import org.apache.hadoop.io.Text;

public class ToUpperUDF extends UDF {
    public Text evaluate(Text input) {
        if (input == null) return null;
        return new Text(input.toString().toUpperCase());
    }
}
```

## Compile and package (Linux terminal)
```bash
javac -cp "$HIVE_HOME/lib/*:$HADOOP_HOME/share/hadoop/common/*" StringLengthUDF.java
jar -cvf StringLengthUDF.jar StringLengthUDF.class
hdfs dfs -put StringLengthUDF.jar /user/student/

javac -cp "$HIVE_HOME/lib/*:$HADOOP_HOME/share/hadoop/common/*" ToUpperUDF.java
jar -cvf ToUpperUDF.jar ToUpperUDF.class
hdfs dfs -put ToUpperUDF.jar /user/student/
hive
```

## Hive shell
```sql
ADD JAR hdfs:///user/student/StringLengthUDF.jar;
CREATE TEMPORARY FUNCTION str_length AS 'StringLengthUDF';
SELECT str_length('Ravi');
SELECT str_length('Ravi'), str_length('Srilakshmi'), str_length('Arun');
DROP TEMPORARY FUNCTION str_length;

ADD JAR hdfs:///user/student/ToUpperUDF.jar;
CREATE TEMPORARY FUNCTION to_upper AS 'ToUpperUDF';
SELECT to_upper('ravi');
DROP TEMPORARY FUNCTION to_upper;
```

Expected results: `4`; then `4, 10, 4`; and `RAVI`.
