# Experiment 7 - Pig extraction from a fictional comma-separated sample

Training-only sample data; do not use actual credentials.

## Linux terminal
```bash
cat > passwords.txt <<'EOF'
Rama,R12345,root
Krishna,K53412,superuser
Suresh,T5342s3,root
Laxmi,L43t56*,superuser
EOF
hdfs dfs -mkdir -p /user/hduser
hdfs dfs -put passwords.txt /user/hduser/passwords.txt
pig
```

## Pig `grunt>` shell
```pig
a = LOAD '/user/hduser/passwords.txt' USING PigStorage(',')
    AS (uname:chararray, sample_value:chararray, grp:chararray);
selected = FOREACH a GENERATE uname, sample_value;
DUMP selected;
```

The lab manual calls this a login-credential extraction exercise, but the file is fictional sample data. The real Linux `/etc/passwd` file has a different format and does not normally store plaintext passwords.
