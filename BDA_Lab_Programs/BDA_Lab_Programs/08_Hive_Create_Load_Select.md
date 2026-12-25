# Experiment 8 - Hive database, table and data loading

## Linux terminal
```bash
cat > test1.txt <<'EOF'
1,john,70000,1
2,hari,70848,2
3,ramu,69489,2
4,teju,97582,1
5,shiva,79050,2
6,giri,58170,1
7,raju,89792,2
8,bindu,80802,1
9,sindhu,70179,2
10,vicky,87982,1
EOF
hdfs dfs -mkdir -p /user/student/test
hdfs dfs -put test1.txt /user/student/test/test1.txt
hive
```

## Hive `hive>` shell
```sql
CREATE DATABASE my_database;
USE my_database;

CREATE TABLE emp1 (
    eno INT,
    ename STRING,
    salary INT,
    dno INT
)
ROW FORMAT DELIMITED
FIELDS TERMINATED BY ','
LINES TERMINATED BY '\n'
STORED AS TEXTFILE;

LOAD DATA INPATH '/user/student/test/test1.txt' INTO TABLE emp1;
SELECT * FROM emp1;
```

Note: `LOAD DATA INPATH` may move the source file into the Hive table directory. Check the HDFS path before rerunning.
