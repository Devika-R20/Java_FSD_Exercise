#!/usr/bin/env bash
set -e
cd "$(dirname "$0")"
rm -rf out && mkdir out
find src -name '*.java' -print0 | xargs -0 javac --release 17 -d out
java -cp out com.ridehailing.app.Main
