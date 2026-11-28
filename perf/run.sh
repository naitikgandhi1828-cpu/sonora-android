#!/bin/bash
# Measures cold start, idle redraws/CPU and scroll/tab jank of each APK in perf/apks.
# Output: perf/out/report.txt + screenshots.
OUT=perf/out; mkdir -p $OUT
R=$OUT/report.txt
sleep 30
# The emulator's launcher ANRs under load and its dialog covers the app: switch it off.
adb shell pm disable-user --user 0 com.google.android.apps.nexuslauncher >/dev/null 2>&1
adb shell settings put global hide_error_dialogs 1
adb shell am broadcast -a android.intent.action.CLOSE_SYSTEM_DIALOGS >/dev/null 2>&1
sleep 10
size=$(adb shell wm size | tr -d '\r'); echo "$size" | tee -a $R
W=$(echo "$size" | grep -o '[0-9]*x[0-9]*' | tail -1 | cut -dx -f1); H=$(echo "$size" | grep -o '[0-9]*x[0-9]*' | tail -1 | cut -dx -f2)
tap() { # tap the first matching text; returns 1 if none
  adb shell uiautomator dump /sdcard/ui.xml >/dev/null 2>&1; adb pull /sdcard/ui.xml $OUT/ui.xml >/dev/null 2>&1
  xy=$(python3 perf/ui.py $OUT/ui.xml "$@") || return 1
  echo "tap $1 at $xy" | tee -a $R; adb shell input tap $xy; return 0
}
ticks() { adb shell cat /proc/$1/stat 2>/dev/null | awk '{print $14+$15}'; }
frames() { adb shell dumpsys gfxinfo $1 | grep -E "Total frames rendered|Janky frames:|50th percentile|90th percentile|99th percentile|Slow UI thread|Frame deadline missed:" | tr -d '\r' | sed "s/^/  $2 /" | tee -a $R; }
measure() { # name pkg pid action...
  local name=$1 pkg=$2 pid=$3; shift 3
  adb shell dumpsys gfxinfo $pkg reset >/dev/null; local t0=$(ticks $pid)
  eval "$@"
  local t1=$(ticks $pid); echo "[$name] cpu $((t1-t0)) ticks (100 = 1 core-second)" | tee -a $R
  frames $pkg $name
}
swipes='for k in 1 2 3 4 5; do adb shell input swipe $((W/2)) $((H*3/4)) $((W/2)) $((H/4)) 200; sleep 0.7; adb shell input swipe $((W/2)) $((H/4)) $((W/2)) $((H*3/4)) 200; sleep 0.7; done'
for apk in perf/apks/*.apk; do
  name=$(basename "$apk" .apk)
  echo "=== $name ===" | tee -a $R
  adb uninstall com.sonora.wave >/dev/null 2>&1
  adb install -r -g "$apk" >/dev/null 2>&1 || adb install -r "$apk" | tee -a $R
  pkg=$(aapt dump badging "$apk" | sed -n "s/package: name='\([^']*\)'.*/\1/p")
  act=$(adb shell cmd package resolve-activity --brief "$pkg" | tail -1 | tr -d '\r')
  for i in 1 2 3; do
    adb shell am force-stop $pkg; sleep 2
    adb shell am start-activity -W -n "$act" | grep -E "TotalTime" | tr -d '\r' | sed "s/^/cold$i /" | tee -a $R
    sleep 5
  done
  # Get past the welcome screen and permission prompts.
  for k in 1 2 3 4 5 6 7 8; do
    tap "Close app" "Continue as Guest" "Close" "Allow" "Skip" "Not now" "Continue" "Done" "Got it" "OK" "Later" "Maybe later" || break
    sleep 4
  done
  sleep 15
  tap "Close" "Not now" "Close app" && sleep 3
  adb exec-out screencap -p > $OUT/$name-1home.png
  pid=$(adb shell pidof $pkg | tr -d '\r'); echo "pid $pid" | tee -a $R
  measure idle10s $pkg $pid "sleep 10"
  measure scroll $pkg $pid "$swipes"
  adb exec-out screencap -p > $OUT/$name-2scrolled.png
  n=3
  for tab in "Stats" "Library" "Feed"; do
    if tap "$tab"; then
      sleep 3; measure "tab-$tab-idle5s" $pkg $pid "sleep 5"
      measure "tab-$tab-scroll" $pkg $pid "$swipes"
      adb exec-out screencap -p > $OUT/$name-$n-$tab.png; n=$((n+1))
    fi
  done
  adb shell dumpsys meminfo $pkg | grep -E "TOTAL PSS" | head -1 | tr -d '\r' | tee -a $R
  adb shell top -b -n 1 -H -p $pid  2>/dev/null | head -25 | tr -d '\r' >> $R
  adb shell am force-stop $pkg
done
