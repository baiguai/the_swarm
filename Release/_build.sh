#!/usr/bin/env bash
set -e

DIR="$(cd "$(dirname "$0")" && pwd)/../"

echo "Compiling sources..."
javac -d "$DIR/Compiled" "$DIR/Code"/*.java

cp "$DIR/Code/manifest.txt" "$DIR/Compiled/"
cp "$DIR/Release/swarm.config" "$DIR/Compiled/"

echo "Building JAR..."
cd "$DIR/Compiled"
jar cfm "$DIR/Release/TheSwarm.jar" manifest.txt *.class Assets/

rm -f manifest.txt swarm.config

echo "Done! JAR created at Release/TheSwarm.jar"
