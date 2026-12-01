#!/bin/zsh
cd "$(dirname "$0")"
mkdir -p out
javac -encoding UTF-8 -d out Game_Demo_1/*.java || exit 1
jar --create --file 特工训练营.jar --main-class Game_Demo_1.CampWindow -C out .
echo "完成：java -jar 特工训练营.jar"
