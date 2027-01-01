#!/bin/bash
# Plays the same songs with the same Sonora settings in Sonora 1.9, the shipped
# Sonora+ and the new Sonora+, and records what the phone outputs.
# Raw recordings stay in e2e/work/rec; e2e/out (published) gets MP3 copies.
W=e2e/work; O=e2e/out; C=e2e/work/rec; mkdir -p $O $C; exec > >(tee -a $O/run.log) 2>&1
sleep 20; adb root; sleep 5; adb wait-for-device
for f in sonora19.dex eqcompare.dex; do adb push $W/$f /data/local/tmp/$f; done
adb shell "CLASSPATH=/data/local/tmp/sonora19.dex:/data/local/tmp/eqcompare.dex app_process /data/local/tmp EqCompare" 2>&1 | tee $O/compare.txt
adb shell mkdir -p /sdcard/Music; adb push $W/stereo.wav /sdcard/Music/stereo.wav; adb push $W/mono.wav /sdcard/Music/mono.wav
adb shell settings put global hide_error_dialogs 1
adb shell pm disable-user --user 0 com.google.android.apps.nexuslauncher
adb shell cmd media_session volume --stream 3 --set 15; adb shell dumpsys audio | grep -A6 "STREAM_MUSIC" | head -8
put() { # pkg prefs-file local-xml
  local uid=$(adb shell stat -c %u /data/data/$1 | tr -d '\r')
  adb shell mkdir -p /data/data/$1/shared_prefs; adb push $3 /data/data/$1/shared_prefs/$2 >/dev/null
  adb shell "chown -R $uid:$uid /data/data/$1/shared_prefs; chmod 771 /data/data/$1/shared_prefs; chmod 660 /data/data/$1/shared_prefs/$2; restorecon -R /data/data/$1/shared_prefs"; }
tap() { # first matching text on screen
  adb shell uiautomator dump /sdcard/ui.xml >/dev/null 2>&1; adb pull /sdcard/ui.xml $W/ui.xml >/dev/null 2>&1
  xy=$(python3 perf/ui.py $W/ui.xml "$@" 2>/dev/null) || return 1
  echo "tap $1 at $xy"; adb shell input tap $xy; }
playing() { adb shell dumpsys media_session | grep -A12 "$1" | grep -qE "state=(PLAYING|3)|state=PlaybackState \{state=(PLAYING|3)"; }
take() { # name pkg activity song
  adb logcat -c
  adb shell am start -n $2/$3 -a android.intent.action.VIEW -d file:///sdcard/Music/$4 -t audio/x-wav | tail -1
  sleep 12; tap "Close app" "Wait" && sleep 2
  if [ $2 = com.sonora.player ]; then tap "Library"; sleep 2; tap "Shuffle All"; sleep 2; fi
  for k in 1 2 3; do playing $2 && break; adb shell input keyevent 126; sleep 3; done
  playing $2 && echo "$1: playing" || { echo "$1: NOT playing"; adb shell dumpsys media_session > $O/$1.session.txt; }
  # Android's own output mix, before the (missing) speaker: 48 kHz, 16-bit, stereo.
  (sleep 6; adb shell cmd media_session volume --stream 3 --set 15 >/dev/null; sleep 6; adb exec-out screencap -p > $O/$1.png
  adb shell dumpsys media.audio_flinger > $O/$1.flinger.txt
  # Whose sound is this? The one active track must belong to the app under test.
  local pid=$(adb shell pidof $2 | tr -d '\r')
  if grep -qE "^ +[0-9]+ +yes +$pid " $O/$1.flinger.txt; then echo "$1: recorded $2"; else echo "$1: WRONG APP"; touch $C/$1.wrong; fi) &
  timeout 60 scrcpy --no-window --no-video --no-control --no-playback --audio-source=output --audio-codec=raw --record=$C/$1.wav --time-limit=32 2>&1 | grep -vE "^$" | tail -4
  wait; ls -la $C/$1.wav | awk '{print $5,$9}'
  adb logcat -d | grep -iE "AudioEffect|SystemEffects|Published audio|NativeProcessingAudioSink|SonoraS|AndroidRuntime|MusicPlayer" | tail -60 > $O/$1.logcat.txt
  [ $2 = com.sonora.player ] && adb shell cat /data/data/$2/shared_prefs/sonora.settings.xml > $O/$1.prefs.xml
  adb shell am force-stop $2; sleep 3; }
for tag in sonora old new; do
  apk=$W/apks/$tag.apk; [ -f $apk ] || { echo "no $apk"; continue; }
  pkg=$(aapt dump badging $apk | sed -n "s/package: name='\([^']*\)'.*/\1/p"); echo "=== $tag $pkg $(aapt dump badging $apk | sed -n "s/.*versionName='\([^']*\)'.*/\1/p" | head -1)"
  [ $tag = new ] && adb uninstall com.sonora.plus; adb install -r -g $apk | tail -1
  adb shell appops set --uid $pkg MANAGE_EXTERNAL_STORAGE allow
  if [ $tag = sonora ]; then act=com.sonora.player.MainActivity; file=sonora.settings.xml; kind=sonora; else act=com.lastwave.app.MainShellActivity; file=sonora_eq.xml; kind=plus; fi
  adb shell am start -n $pkg/$act | tail -1; sleep 25; adb exec-out screencap -p > $O/$tag-first.png; adb shell am force-stop $pkg; sleep 2
  [ $kind = plus ] && put $pkg first_wave.xml $W/first_wave.xml
  for sc in bassboost custom full; do put $pkg $file $W/$sc.$kind.xml; take $sc.$tag $pkg $act stereo.wav; done
  # Sonora plays its whole library: leave only the mono song in it.
  if [ $tag = sonora ]; then adb shell pm clear $pkg; adb shell appops set --uid $pkg MANAGE_EXTERNAL_STORAGE allow; adb shell pm grant $pkg android.permission.POST_NOTIFICATIONS
    adb shell am start -n $pkg/$act | tail -1; sleep 15; adb shell am force-stop $pkg; sleep 2; fi
  put $pkg $file $W/full.$kind.xml; take mono.$tag $pkg $act mono.wav
  # Gone before Sonora+ plays: a "play" key would wake Sonora up instead.
  [ $tag = sonora ] && adb uninstall $pkg
done
for f in $C/*.wrong; do [ -f "$f" ] && mv "${f%.wrong}.wav" "${f%.wrong}.discarded"; done
python3 e2e/analyze.py $C 2>&1 | tee $O/result.txt
for f in $C/*.wav; do ffmpeg -loglevel error -y -i $f -b:a 96k $O/$(basename $f .wav).mp3; done
true
