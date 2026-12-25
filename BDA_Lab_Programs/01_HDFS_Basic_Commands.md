# Experiment 1 - Basic HDFS commands

```bash
# Create local working folder and sample files
mkdir test
cd test
echo "Computer Networks" > subject1
echo "Big Data Analytics" > subject2
echo "Operating Systems" > subject3
ls

# Create HDFS folders
hdfs dfs -mkdir -p /college/cse
hdfs dfs -mkdir -p /college/ece

# Upload local files
hdfs dfs -put subject1 subject2 subject3 /college/cse/
hdfs dfs -ls /college/cse

# Copy two files
hdfs dfs -cp /college/cse/subject1 /college/ece/
hdfs dfs -cp /college/cse/subject2 /college/ece/

# Move third file
hdfs dfs -mv /college/cse/subject3 /college/ece/

# Verify
hdfs dfs -ls /college/cse
hdfs dfs -ls /college/ece
hdfs dfs -ls -R /college

# Cleanup as required by the experiment
hdfs dfs -rm /college/cse/subject2
hdfs dfs -rm -r /college/ece
hdfs dfs -rm -r /college
hdfs dfs -ls /

# Other useful commands
hdfs dfs -cat /path/file
hdfs dfs -get /path/file .
hdfs dfs -du -h /path
hdfs dfs -df -h
hdfs dfsadmin -report
```

HDFS web UI in the manual: `http://192.168.5.100:9870` (use your lab's configured URL).
