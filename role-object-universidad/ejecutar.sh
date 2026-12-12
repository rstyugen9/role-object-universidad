#!/usr/bin/env bash
# Compila y ejecuta el caso de uso (requiere JDK 17 o superior)
set -e
cd "$(dirname "$0")"
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -cp out universidad.Principal
