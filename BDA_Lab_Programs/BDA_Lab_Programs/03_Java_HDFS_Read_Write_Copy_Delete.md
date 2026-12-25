# Experiment 3 - Java program to write, read, copy and delete HDFS files

## HDFSSimpleExample.java
```java
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.fs.FileUtil;
import org.apache.hadoop.fs.FSDataOutputStream;
import org.apache.hadoop.fs.FSDataInputStream;

public class HDFSSimpleExample {
    public static void main(String[] args) throws Exception {
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);

        Path writePath = new Path("/user/student/hdfsfile.txt");
        Path copyPath = new Path("/user/student/hdfsfile_copy.txt");

        try (FSDataOutputStream out = fs.create(writePath, true)) {
            out.write("Hello, HDFS!".getBytes("UTF-8"));
        }

        byte[] data = new byte[(int) fs.getFileStatus(writePath).getLen()];
        try (FSDataInputStream in = fs.open(writePath)) {
            in.readFully(0, data);
        }
        System.out.println(new String(data, "UTF-8"));

        FileUtil.copy(fs, writePath, fs, copyPath, false, true, conf);
        fs.delete(writePath, false);
        fs.delete(copyPath, false);
        fs.close();
    }
}
```

## Compile and run
```bash
javac -cp "$(hadoop classpath)" HDFSSimpleExample.java
jar -cvf HDFSSimpleExample.jar HDFSSimpleExample.class
hadoop jar HDFSSimpleExample.jar HDFSSimpleExample
```
Expected console output: `Hello, HDFS!`
