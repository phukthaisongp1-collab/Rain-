#!/usr/bin/env bash
set -Eeuo pipefail

DIAGNOSTICS_DIR="build/ci-diagnostics"
mkdir -p "$DIAGNOSTICS_DIR"

test_status=0
if ./gradlew --no-daemon --stacktrace --info connectedDebugAndroidTest; then
  echo "Instrumentation tests completed successfully."
else
  test_status=$?
  echo "Instrumentation tests failed with exit code $test_status."
fi

echo "=== Capturing emulator diagnostics before shutdown ==="
adb logcat -d -t 6000 > "$DIAGNOSTICS_DIR/emulator-logcat.txt" 2>&1 || true
adb shell dumpsys activity activities > "$DIAGNOSTICS_DIR/activity-state.txt" 2>&1 || true
adb shell dumpsys window windows > "$DIAGNOSTICS_DIR/window-state.txt" 2>&1 || true
adb devices -l > "$DIAGNOSTICS_DIR/adb-devices.txt" 2>&1 || true

echo "=== Instrumentation result files ==="
for report_root in app/build/outputs/androidTest-results app/build/reports/androidTests; do
  if [[ -d "$report_root" ]]; then
    find "$report_root" -type f -print
  fi
done

echo "=== Instrumentation test failures ==="
python3 - <<'PY'
import glob
import xml.etree.ElementTree as ET

files = glob.glob("app/build/outputs/androidTest-results/**/*.xml", recursive=True)
failures = 0
for path in sorted(files):
    try:
        root = ET.parse(path).getroot()
    except (ET.ParseError, OSError):
        continue
    for case in root.iter("testcase"):
        for failure in list(case.findall("failure")) + list(case.findall("error")):
            failures += 1
            suite = root.attrib.get("name", "unknown-suite")
            print(f"FAILED: {suite}#{case.attrib.get('name', 'unknown-test')}")
            print(f"TYPE: {failure.attrib.get('type', 'unknown')}")
            print(f"MESSAGE: {failure.attrib.get('message', '')}")
            if failure.text:
                print(f"DETAILS: {failure.text[:12000]}")
if not files:
    print("No instrumentation XML files were produced.")
elif failures == 0:
    print(f"Parsed {len(files)} XML file(s); no failure/error elements found.")
else:
    print(f"Total instrumentation failures/errors: {failures}")

PY

exit "$test_status"
