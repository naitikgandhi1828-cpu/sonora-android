#!/bin/bash
# Measures cold start, idle redraws/CPU and scroll jank of each APK in perf/apks.
# Output: perf/out/report.txt + screenshots.
OUT=perf/out; mkdir -p $OUT
R=$OUT/report.txt
adb shell settings put global window_animation_scale 1
adb shell settings put global transition_animation_scale 1
adb shell settings put global animator_duration_scale 1
for apk in perf/apks/*.apk; do
  name=$(basename "$apk" .apk)
  echo "=== $name ===" | tee -a $R
  adb install -r -g "$apk" >/dev/null 2>&1 || adb install -r "$apk" | tee -a $R
  pkg=$(aapt2 dump packagename "$apk" 2>/dev/null || aapt dump badging "$apk" | sed -n "s/package: name='\([^']*\)'.*/\1/p")
  act=$(adb shell cmd package resolve-activity --brief "$pkg" | tail -1 | tr -d '\r')
  echo "package $pkg activity $act" | tee -a $R
  for i in 1 2 3 4; do
    adb shell am force-stop $pkg; sleep 2
    adb shell am start-activity -W -n "$act" | grep -E "TotalTime|WaitTime" | tr -d '\r' | sed "s/^/cold$i /" | tee -a $R
    sleep 6
  done
  sleep 8
  adb exec-out screencap -p > $OUT/$name-home.png
  pid=$(adb shell pidof $pkg | tr -d '\r')
  t0=$(adb shell cat /proc/$pid/stat | awk '{print $14+$15}')
  adb shell dumpsys gfxinfo $pkg reset >/dev/null
  sleep 10
  t1=$(adb shell cat /proc/$pid/stat | awk '{print $14+$15}')
  echo "idle 10s: cpu ticks $((t1-t0)) (100 ticks = 1 core-second)" | tee -a $R
  adb shell dumpsys gfxinfo $pkg | grep -E "Total frames rendered|Janky frames" | sed 's/^/idle /' | tr -d '\r' | tee -a $R
  adb shell dumpsys gfxinfo $pkg reset >/dev/null
  t0=$(adb shell cat /proc/$pid/stat | awk '{print $14+$15}')
  for k in 1 2 3 4 5 6; do
    adb shell input swipe 540 1700 540 600 250; sleep 0.8
    adb shell input swipe 540 600 540 1700 250; sleep 0.8
  done
  t1=$(adb shell cat /proc/$pid/stat | awk '{print $14+$15}')
  echo "scroll: cpu ticks $((t1-t0))" | tee -a $R
  adb shell dumpsys gfxinfo $pkg | grep -E "Total frames rendered|Janky frames|50th percentile|90th percentile|99th percentile|Slow UI thread|Slow bitmap|Slow issue draw|Frame deadline missed" | sed 's/^/scroll /' | tr -d '\r' | tee -a $R
  adb exec-out screencap -p > $OUT/$name-scrolled.png
  adb shell dumpsys meminfo $pkg | grep -E "TOTAL PSS|TOTAL:" | head -1 | tr -d '\r' | tee -a $R
  adb shell top -b -n 1 -H -p $pid 2>/dev/null | head -20 | tr -d '\r' >> $R
  adb shell am force-stop $pkg
done
