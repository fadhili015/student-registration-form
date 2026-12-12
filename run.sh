#!/usr/bin/env bash
#
# Build and run the Student Registration Form (JavaFX).
#
# Works whether your JDK already ships JavaFX (JDK 8-10) or you use the
# standalone JavaFX SDK (JDK 11+). Set JAVA_FX_PATH to the SDK's lib
# directory if it is not auto-detected.
#
set -euo pipefail

DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$DIR"

JFX_PATH="${JAVA_FX_PATH:-}"
if [[ -z "$JFX_PATH" ]]; then
    for candidate in /opt/javafx-sdk/lib /usr/share/openjfx/lib "$HOME/javafx-sdk/lib"; do
        if [[ -d "$candidate" ]]; then
            JFX_PATH="$candidate"
            break
        fi
    done
fi

if [[ -n "$JFX_PATH" ]]; then
    echo "Using JavaFX modules from: $JFX_PATH"
    javac --module-path "$JFX_PATH" \
          --add-modules javafx.controls,javafx.fxml \
          StudentRegistrationApp.java
    java  --module-path "$JFX_PATH" \
          --add-modules javafx.controls,javafx.fxml \
          StudentRegistrationApp
else
    echo "No JavaFX SDK path detected; assuming JavaFX is bundled in the JDK (JDK 8-10)."
    javac StudentRegistrationApp.java
    java  StudentRegistrationApp
fi
