# Experiment 2 - Hadoop MapReduce Word Count

Create three Java files in one directory.

## WordCountMapper.java
```java
import java.io.IOException;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Mapper;

public class WordCountMapper extends Mapper<LongWritable, Text, Text, LongWritable> {
    private static final LongWritable ONE = new LongWritable(1);

    public void map(LongWritable key, Text value, Context context)
            throws IOException, InterruptedException {
        String[] words = value.toString().toLowerCase().split("\\s+");
        for (String word : words) {
            if (!word.isEmpty()) context.write(new Text(word), ONE);
        }
    }
}
```

## WordCountReducer.java
```java
import java.io.IOException;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Reducer;

public class WordCountReducer extends Reducer<Text, LongWritable, Text, LongWritable> {
    public void reduce(Text key, Iterable<LongWritable> values, Context context)
            throws IOException, InterruptedException {
        long sum = 0;
        for (LongWritable value : values) sum += value.get();
        context.write(key, new LongWritable(sum));
    }
}
```

## WordCountDriver.java
```java
import java.io.IOException;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class WordCountDriver {
    public static void main(String[] args)
            throws IOException, ClassNotFoundException, InterruptedException {
        if (args.length != 2) {
            System.err.println("Usage: WordCountDriver <input> <output>");
            System.exit(2);
        }
        Job job = Job.getInstance();
        job.setJarByClass(WordCountDriver.class);
        job.setJobName("WordCount");
        job.setMapperClass(WordCountMapper.class);
        job.setReducerClass(WordCountReducer.class);
        job.setOutputKeyClass(Text.class);
        job.setOutputValueClass(LongWritable.class);
        FileInputFormat.addInputPath(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));
        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }
}
```

## Execute (Linux terminal)
```bash
mkdir -p wc_classes
javac -cp "$(hadoop classpath)" -d wc_classes WordCountMapper.java WordCountReducer.java WordCountDriver.java
jar -cvf WordCount.jar -C wc_classes .
printf "Hadoop is fun\nHadoop is scalable\n" > input.txt
hdfs dfs -mkdir -p /user/student/wc_input
hdfs dfs -put input.txt /user/student/wc_input/
# Output directory must not already exist
hadoop jar WordCount.jar WordCountDriver /user/student/wc_input /user/student/wc_output
hdfs dfs -cat /user/student/wc_output/part-r-00000
```

If rerunning, remove the previous output directory first:
`hdfs dfs -rm -r /user/student/wc_output`
