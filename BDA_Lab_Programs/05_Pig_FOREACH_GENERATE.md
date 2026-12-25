# Experiment 5 - Pig FOREACH and GENERATE

## Create and upload data (Linux terminal)
```bash
cat > employee008.txt <<'EOF'
101,Ravi,22,25000
102,Varun,21,30000
103,Anil,23,28000
104,John,24,35000
EOF
hdfs dfs -put employee008.txt employee008copy.txt
pig
```

## Pig commands inside `grunt>`
```pig
emp = LOAD 'employee008copy.txt' USING PigStorage(',')
    AS (id:int, name:chararray, age:int, salary:int);
result = FOREACH emp GENERATE name, age;
DUMP result;
```

Expected output:
```text
(Ravi,22)
(Varun,21)
(Anil,23)
(John,24)
```
