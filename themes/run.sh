#!/bin/bash
# Screenshots of every Sonora theme on an emulator: Home, Library, Settings, Now Playing,
# and Now Playing again on a small phone with large text. Results -> themes/out.
O=themes/out; W=themes/work; mkdir -p $O $W; exec > >(tee -a $O/log.txt) 2>&1
P=com.sonora.plus; A=$P/com.lastwave.app.MainShellActivity; D=/data/data/$P
sleep 20; adb root; sleep 5; adb wait-for-device
adb shell settings put global hide_error_dialogs 1
adb shell pm disable-user --user 0 com.google.android.apps.nexuslauncher >/dev/null 2>&1
python3 themes/make.py $W/demo $P
adb install -r -g $W/app.apk | tail -1
ui() { rm -f $W/ui.xml; adb shell rm -f /sdcard/ui.xml; adb shell uiautomator dump /sdcard/ui.xml >/dev/null 2>&1; adb pull /sdcard/ui.xml $W/ui.xml >/dev/null 2>&1; }
tap() { for k in 1 2; do ui; xy=$(python3 perf/ui.py $W/ui.xml "$@" 2>/dev/null) && { adb shell input tap $xy; echo "  tap $1 ($xy)"; return 0; }; sleep 1.5; done; echo "  no $*"; return 1; }
shot() { adb exec-out screencap -p > $O/$1.png; }
own() { local u=$(adb shell stat -c %u $D | tr -d '\r'); adb shell "chown -R $u:$u $*; restorecon -R $*" >/dev/null 2>&1; }
start() { adb shell am start -n $A >/dev/null; sleep ${1:-9}; }
start 12; adb shell am force-stop $P; sleep 1 # past LastWave's first-run pages
printf '<?xml version="1.0" encoding="utf-8" standalone="yes" ?>\n<map>\n<string name="step">done</string>\n<boolean name="guest" value="true" />\n</map>\n' > $W/f.xml
adb push $W/f.xml $D/shared_prefs/first_wave.xml >/dev/null; adb shell chmod 660 $D/shared_prefs/first_wave.xml; own $D/shared_prefs
start 14; for k in 1 2 3; do tap "Allow" "Close app" "Wait"; tap "Continue as Guest" || break; sleep 7; done
for k in 1 2 3; do tap "Allow" "Close" "Not now" "Skip" || break; sleep 3; done
sleep 3; tap "Don't show again" "Don’t show again" && tap "OK, thanks"; sleep 2
sleep 4; shot 00-default-home
adb shell am force-stop $P; sleep 1
adb shell mkdir -p $D/files/demo; adb push $W/demo/. $D/files/demo/ >/dev/null; own $D/files/demo
wear() { # theme id, '' for none: as the picker leaves it, with a song waiting
  adb shell am force-stop $P; sleep 1
  if [ -n "$1" ]; then adb shell "rm -rf $D/files/skins/$1; mkdir -p $D/files/skins"; adb push $W/skins/$1 $D/files/skins/$1 >/dev/null; own $D/files/skins; fi
  printf '<?xml version="1.0" encoding="utf-8" standalone="yes" ?>\n<map>\n<string name="active">%s</string>\n<string name="active_player">%s</string>\n<string name="active_lyrics">%s</string>\n</map>\n' "$1" "$1" "$1" > $W/s.xml
  adb push $W/s.xml $D/shared_prefs/lastwave_skins.xml >/dev/null
  python3 - "$W/demo/session.json" > $W/q.xml <<'E'
import sys, html
print('<?xml version="1.0" encoding="utf-8" standalone="yes" ?>\n<map>\n<string name="active_session">' + html.escape(open(sys.argv[1]).read(), quote=True) + '</string>\n</map>')
E
  adb push $W/q.xml $D/shared_prefs/lastwave_playback_session.xml >/dev/null
  adb shell "chmod 660 $D/shared_prefs/*"; own $D/shared_prefs; }
player() { tap "Evening Light" && sleep 3; tap "Play" ; sleep 5; }
ids="$1"; [ -z "$ids" ] && ids=$(cd $W/skins && ls -d sonora-* )
for id in $ids; do
  t=${id#sonora-}; echo "== $t"; adb logcat -c
  wear $id; start 11; tap "OK, thanks" "Close app" "Not now" >/dev/null && sleep 2; shot $t-1-home
  tap "Library" && sleep 3 && shot $t-2-library
  tap "Feed" && sleep 2; adb shell input tap 965 197; sleep 2.5; tap "Settings" && sleep 3 && shot $t-3-settings
  adb shell input keyevent BACK; sleep 1.5; ui; python3 perf/ui.py $W/ui.xml "Evening Light" >/dev/null 2>&1 || { adb shell input keyevent BACK; sleep 1.5; }
  player; shot $t-4-player
  tap "Lyrics" && sleep 2; shot $t-5-lyrics
  adb shell am force-stop $P
  adb logcat -d -b crash | tail -40 > $W/c.txt; [ -s $W/c.txt ] && grep -q "$P" $W/c.txt && { cp $W/c.txt $O/$t-crash.txt; echo "  CRASH"; }
  adb logcat -d | grep -iE "SkinShader|SkinTheming|SkinStore|SonoraThemes|SkinParser" | tail -8
done
# A small phone with large text: does everything still fit?
adb shell wm size 720x1280; adb shell wm density 320; adb shell settings put system font_scale 1.3; sleep 3
for id in $ids; do wear $id; start 8; tap "OK, thanks" >/dev/null && sleep 1; player; shot ${id#sonora-}-6-small; done
adb shell wm size reset; adb shell wm density reset; adb shell settings put system font_scale 1.0; sleep 3
[ -n "$2" ] || exit 0
# The picker, as a person uses it.
wear ""; start 10; tap "OK, thanks" >/dev/null && sleep 2; adb shell input tap 965 197; sleep 2.5; tap "Settings"; sleep 3; shot 90-settings; tap "Themes"; sleep 4; shot 91-themes
tap "Flat"; sleep 4; shot 92-picked; adb shell input swipe 540 1900 540 500 400; sleep 2; tap "Neubrutalism" "Aurora" "Dark Mode"; sleep 4; shot 93-picked
adb shell input keyevent BACK; sleep 2; shot 94-settings; adb shell ls -la $D/files/skins
adb logcat -d -b crash | grep -A25 "$P" | head -60
true
