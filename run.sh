#!/usr/bin/env bash
set -e
cd "$(dirname "$0")"
javac --release 11 *.java
java Main
