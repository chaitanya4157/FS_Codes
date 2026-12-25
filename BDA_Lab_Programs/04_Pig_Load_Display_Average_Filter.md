# Experiments 4 and 6 - Pig LOAD, DUMP, AVG and FILTER

## Create employee file in Linux terminal
```bash
cat > emp4.txt <<'EOF'
101,John,50000,1
102,Alice,60000,2
103,Bob,55000,1
104,Charlie,70000,3
105,David,48000,2
EOF
hdfs dfs -put emp4.txt emp4.txt
pig
```

## Commands inside `grunt>`
```pig
a = LOAD 'emp4.txt' USING PigStorage(',')
    AS (eno:int, ename:chararray, sal:int, did:int);
DUMP a;

grouped_data = GROUP a ALL;
avg_salary = FOREACH grouped_data GENERATE AVG(a.sal);
DUMP avg_salary;

-- Filter rows with missing employee number or salary
clean_data = FILTER a BY eno IS NOT NULL AND sal IS NOT NULL;
grouped_clean = GROUP clean_data ALL;
avg_clean = FOREACH grouped_clean GENERATE AVG(clean_data.sal);
DUMP avg_clean;
```

Expected average salary: `56600.0`.
