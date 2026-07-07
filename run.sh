#!/bin/sh
# Compile toutes les versions puis exécute les quatre programmes principaux.
# Usage : ./run.sh
set -e
cd "$(dirname "$0")"

echo "== Compilation =="
mkdir -p out
javac -d out src/version1/*.java src/version2/*.java \
             src/interpreteur/*.java src/compilateur/*.java
echo "OK"

echo
echo "########## VERSION 1 ##########"
java -cp out version1.Principale

echo
echo "########## VERSION 2 ##########"
java -cp out version2.Principale

echo
echo "########## INTERPRETEUR ##########"
java -cp out interpreteur.Principale

echo
echo "########## COMPILATEUR ##########"
java -cp out compilateur.Principale
