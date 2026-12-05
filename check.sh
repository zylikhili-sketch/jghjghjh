#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
tmp=$(mktemp -d); trap 'rm -rf "$tmp"' EXIT
javac -d "$tmp" src/client/java/dev/lynui/Settings.java src/client/java/dev/lynui/Lang.java src/client/java/dev/lynui/MonoLayout.java src/client/java/dev/lynui/ClickCounter.java src/client/java/dev/lynui/HudPlacement.java src/client/java/dev/lynui/ModuleOptions.java tests/FunctionalSmoke.java tests/MonoLayoutSmoke.java tests/MonoPreview.java tests/SettingsSmoke.java tests/ParseJava.java
java -ea -cp "$tmp" dev.lynui.SettingsSmoke
java -ea -cp "$tmp" dev.lynui.FunctionalSmoke
java -ea -cp "$tmp" dev.lynui.MonoLayoutSmoke
java -cp "$tmp" ParseJava src
python3 - <<'PY'
import ast,json,pathlib
for p in pathlib.Path('src').rglob('*.json'): json.loads(p.read_text())
ast.parse(pathlib.Path('launch.py').read_text())
print('JSON and launcher syntax passed')
PY
