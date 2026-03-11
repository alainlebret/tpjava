#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$ROOT_DIR"

LIB_DIR="$ROOT_DIR/.test-lib"
BUILD_DIR="$ROOT_DIR/.build"
CLASSES_DIR="$BUILD_DIR/classes"
TEST_CLASSES_DIR="$BUILD_DIR/test-classes"

JUNIT_JAR="$LIB_DIR/junit-4.13.2.jar"
HAMCREST_JAR="$LIB_DIR/hamcrest-core-1.3.jar"

mkdir -p "$LIB_DIR" "$CLASSES_DIR" "$TEST_CLASSES_DIR"

echo "Mode de test:"
if [[ "${INCLUDE_NETWORK_TESTS:-0}" == "1" ]]; then
  echo "- complet (tests reseau inclus)"
else
  echo "- standard (tests reseau exclus)"
fi

download_if_missing() {
  local url="$1"
  local dest="$2"
  if [[ ! -f "$dest" ]]; then
    echo "Téléchargement $(basename "$dest")..."
    curl -fsSL "$url" -o "$dest"
  fi
}

download_if_missing "https://repo1.maven.org/maven2/junit/junit/4.13.2/junit-4.13.2.jar" "$JUNIT_JAR"
download_if_missing "https://repo1.maven.org/maven2/org/hamcrest/hamcrest-core/1.3/hamcrest-core-1.3.jar" "$HAMCREST_JAR"

CP="$JUNIT_JAR:$HAMCREST_JAR:$CLASSES_DIR:$TEST_CLASSES_DIR"

echo "Compilation des sources..."
find correction -name "*.java" ! -path "correction/test/*" > "$BUILD_DIR/sources.list"
javac -encoding UTF-8 -d "$CLASSES_DIR" @"$BUILD_DIR/sources.list"

echo "Compilation des tests..."
find correction/test -name "*.java" > "$BUILD_DIR/tests.list"
javac -encoding UTF-8 -cp "$CP" -d "$TEST_CLASSES_DIR" @"$BUILD_DIR/tests.list"

echo "Découverte des classes de test..."
TEST_CLASSES=()
while IFS= read -r test_class; do
  if [[ "${INCLUDE_NETWORK_TESTS:-0}" != "1" ]]; then
    if [[ "$test_class" == "corrige_tp08.server.TcpServerTest" || "$test_class" == "corrige_tp09.server.TcpServerConcurrencyTest" ]]; then
      continue
    fi
  fi
  TEST_CLASSES+=("$test_class")
done < <(find "$TEST_CLASSES_DIR" -name "*Test.class" | sed "s#^$TEST_CLASSES_DIR/##" | sed 's#/#.#g' | sed 's#\.class$##' | sort)

if [[ "${#TEST_CLASSES[@]}" -eq 0 ]]; then
  echo "Aucun test trouvé."
  exit 1
fi

if [[ "${INCLUDE_NETWORK_TESTS:-0}" != "1" ]]; then
  echo "Tests réseau ignorés (exporter INCLUDE_NETWORK_TESTS=1 pour les activer)."
fi

echo "Exécution des tests JUnit (${#TEST_CLASSES[@]} classes)..."
java -cp "$CP" org.junit.runner.JUnitCore "${TEST_CLASSES[@]}"
