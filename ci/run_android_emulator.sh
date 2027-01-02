#!/usr/bin/env bash
set -Eeuo pipefail

DIAGNOSTICS_DIR="build/ci-diagnostics"
APK_PATH="app/build/outputs/apk/debug/app-debug.apk"
AAPT_PATH="$ANDROID_HOME/build-tools/36.0.0/aapt"
mkdir -p "$DIAGNOSTICS_DIR"

capture_diagnostics() {
  local prefix="${1:-failure}"
  adb devices -l > "$DIAGNOSTICS_DIR/${prefix}-adb-devices.txt" 2>&1 || true
  adb logcat -b all -d -t 12000 > "$DIAGNOSTICS_DIR/${prefix}-logcat.txt" 2>&1 || true
  adb shell dumpsys package > "$DIAGNOSTICS_DIR/${prefix}-package-manager.txt" 2>&1 || true
  adb shell dumpsys activity activities > "$DIAGNOSTICS_DIR/${prefix}-activity-state.txt" 2>&1 || true
  adb shell dumpsys activity services > "$DIAGNOSTICS_DIR/${prefix}-activity-services.txt" 2>&1 || true
  adb shell dumpsys window windows > "$DIAGNOSTICS_DIR/${prefix}-window-state.txt" 2>&1 || true
  adb shell service list > "$DIAGNOSTICS_DIR/${prefix}-android-services.txt" 2>&1 || true
  adb shell getprop > "$DIAGNOSTICS_DIR/${prefix}-system-properties.txt" 2>&1 || true
}

on_exit() {
  local status=$?
  if [[ "$status" -ne 0 ]]; then
    echo "Emulator validation failed with exit code $status; collecting diagnostics."
    capture_diagnostics "emulator-failure"
  fi
  exit "$status"
}
trap on_exit EXIT

echo "=== Verify clean emulator package state ==="
if adb shell pm list packages | grep -Fxq "package:com.rain.browser"; then
  echo "RAIN was unexpectedly preinstalled on the clean emulator."
  exit 1
fi

echo "=== Install debug APK ==="
adb install "$APK_PATH"

echo "=== Launch MainActivity ==="
adb shell am start -W -n com.rain.browser/.MainActivity

echo "=== Verify app process ==="
app_pid=""
for attempt in $(seq 1 12); do
  app_pid="$(adb shell pidof com.rain.browser 2>/dev/null | tr -d '\r' || true)"
  if [[ -n "$app_pid" ]]; then
    break
  fi
  sleep 5
done
if [[ -z "$app_pid" ]]; then
  echo "RAIN process was not detected after 60 seconds."
  exit 1
fi
echo "RAIN process detected: $app_pid"

echo "=== Verify APK metadata ==="
"$AAPT_PATH" dump badging "$APK_PATH" | grep -F "package: name='com.rain.browser' versionCode='1' versionName='1.0.0'"
"$AAPT_PATH" dump badging "$APK_PATH" | grep -Fx "sdkVersion:'23'"
"$AAPT_PATH" dump badging "$APK_PATH" | grep -Fx "targetSdkVersion:'36'"

echo "=== Run connected Android instrumentation tests ==="
bash ci/run_android_instrumentation.sh
