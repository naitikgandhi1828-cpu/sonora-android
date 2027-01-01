#!/bin/bash
# Walks Sonora Wave's Sonora screens and saves screenshots + UI dumps (perf/out/walk-*).
OUT=perf/out; mkdir -p $OUT; R=$OUT/walk.txt
python3 --version >> $R 2>&1; which python3 >> $R
sleep 30
adb shell pm disable-user --user 0 com.google.android.apps.nexuslauncher >/dev/null 2>&1
adb shell settings put global hide_error_dialogs 1
sleep 5
n=0
shot() { n=$((n+1)); f=$(printf "%s/walk-%s-%02d-%s" $OUT $tag $n "$1"); adb exec-out screencap -p > $f.png
  adb shell uiautomator dump /sdcard/ui.xml >/dev/null 2>&1; adb pull /sdcard/ui.xml $f.xml >/dev/null 2>&1; echo "shot $f" | tee -a $R; }
tap() { for try in 1 2 3; do
    rm -f $OUT/ui.xml; adb shell rm -f /sdcard/ui.xml
    adb shell uiautomator dump /sdcard/ui.xml 2>&1 | tr -d '\r' >> $OUT/dump.log; adb pull /sdcard/ui.xml $OUT/ui.xml >/dev/null 2>&1
    xy=$(python3 perf/ui.py $OUT/ui.xml "$@" 2>>$OUT/py.log) && { echo "tap $1 at $xy" | tee -a $R; grep -q 'isn.t responding' $OUT/ui.xml && cp $OUT/ui.xml $OUT/anr-$(date +%s).xml; adb shell input tap $xy; return 0; }
    sleep 2; done
  echo "no $*" | tee -a $R; cp $OUT/ui.xml $OUT/miss-$(date +%s).xml 2>/dev/null; return 1; }
up() { adb shell input swipe 540 1900 540 700 300; sleep 1.5; }
for apk in perf/apks/*.apk; do
tag=$(basename $apk .apk | sed 's/^b-//'); n=0
pkg=$(aapt dump badging "$apk" | sed -n "s/package: name='\([^']*\)'.*/\1/p"); echo "apk $apk $pkg" | tee -a $R
from=$(ls perf/from/*.apk 2>/dev/null | head -1)
if [ -n "$from" ]; then # the shipped version first, used once, then updated in place
  adb root; sleep 3; adb install -r -g "$from" | tee -a $R
  adb shell monkey -p $pkg -c android.intent.category.LAUNCHER 1 >/dev/null 2>&1; sleep 15
  for k in 1 2 3; do tap "Allow" "Close app" "Wait"; tap "Continue as Guest" || break; sleep 8; done
  for k in 1 2 3; do tap "Allow" "OK, thanks" "Close" "Not now" "Skip" || break; sleep 4; done
  shot before-update
  adb shell am force-stop $pkg; sleep 2
  uid=$(adb shell stat -c %u /data/data/$pkg | tr -d '\r'); python3 e2e/make.py e2e/work
  adb push e2e/work/custom.plus.xml /data/data/$pkg/shared_prefs/sonora_eq.xml
  adb shell "chown $uid:$uid /data/data/$pkg/shared_prefs/sonora_eq.xml; chmod 660 /data/data/$pkg/shared_prefs/sonora_eq.xml; restorecon /data/data/$pkg/shared_prefs/sonora_eq.xml"
fi
adb install -r -g "$apk" | tee -a $R
adb shell input keyevent KEYCODE_HOME; sleep 2; adb exec-out screencap -p > $OUT/walk-$tag-00-launcher.png
adb shell monkey -p $pkg -c android.intent.category.LAUNCHER 1 >/dev/null 2>&1; sleep 12
for k in 1 2 3; do tap "Allow" "Close app" "Wait"; tap "Continue as Guest" || { echo "fallback guest tap" | tee -a $R; adb shell input tap 540 1329; }; sleep 8; tap "Continue as Guest" >/dev/null || break; done
for k in 1 2 3 4; do tap "Allow" "Close app" "OK, thanks" "Close" "Allow" "Not now" "Skip" || break; sleep 4; done
sleep 8; tap "OK, thanks" "Close" "Not now" "Close app" && sleep 2
shot home
# Settings: try common entry points.
adb shell input tap 965 197; sleep 3; shot profile
tap "Settings" && sleep 3
sleep 1; shot settings
for k in 1 2 3 4 5 6 7 8; do tap "Sonora" && break; tap "Audio & Playback" "Audio" "Playback" "Sound" && sleep 3 && shot audio; tap "Sonora" && break; up; done
sleep 3; shot sonora-eq
adb shell input swipe 540 1700 540 900 400; sleep 2; shot sonora-eq-faders
adb shell input swipe 540 900 540 1700 400; sleep 1
tap "Effects" && sleep 2 && shot sonora-effects
tap "Output" && sleep 2 && shot sonora-output
tap "Equalizer" && sleep 2 && tap "Bass Boost" && sleep 2 && shot sonora-preset
adb shell input swipe 900 450 200 450 300; sleep 1
tap "Library" && sleep 3 && shot sonora-library-1
up; shot sonora-library-2; up; shot sonora-library-3; up; shot sonora-library-4; up; shot sonora-library-5
adb shell cat /data/data/$pkg/shared_prefs/sonora_eq.xml > $OUT/$tag-sonora_eq.xml
adb logcat -d -b crash > $OUT/$tag-crash.txt
adb shell am force-stop $pkg
done
