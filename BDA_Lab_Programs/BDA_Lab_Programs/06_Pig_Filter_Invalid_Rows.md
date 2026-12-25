# Experiment 6 - Pig FILTER and built-in Eval function

This is the manual's additional FILTER example accompanying the employee AVG exercise.

```pig
a = LOAD 'emp4.txt' USING PigStorage(',')
    AS (eno:int, ename:chararray, sal:int, did:int);
clean_data = FILTER a BY eno IS NOT NULL AND sal IS NOT NULL;
grouped_clean = GROUP clean_data ALL;
avg_clean = FOREACH grouped_clean GENERATE AVG(clean_data.sal);
DUMP avg_clean;
```

`FILTER` removes rows that fail the condition. `AVG` is a built-in Pig Eval function; this example does not create a custom Java UDF.
