#!/usr/bin/env bash
set -e

DIR="$(cd "$(dirname "$0")" && pwd)"

"$DIR/_build.sh"

echo "Launching The Swarm..."
java -jar "$DIR/TheSwarm.jar"
