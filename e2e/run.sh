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
adb shell cmd media_session volume --stream 3 --set 15
put() { # pkg prefs-file local-xml
  local uid=$(adb shell stat -c %u /data/data/$1 | tr -d '\r')
  adb shell mkdir -p /data/data/$1/shared_prefs; adb push $3 /data/data/$1/shared_prefs/$2 >/dev/null
  adb shell "chown -R $uid:$uid /data/data/$1/shared_prefs; chmod 771 /data/data/$1/shared_prefs; chmod 660 /data/data/$1/shared_prefs/$2; restorecon -R /data/data/$1/shared_prefs"; }
take() { # name pkg activity song
  adb logcat -c
  parec --device=cap.monitor --format=s16le --rate=48000 --channels=2 > $C/$1.raw & local P=$!
  adb shell am start -n $2/$3 -a android.intent.action.VIEW -d file:///sdcard/Music/$4 -t audio/x-wav | tail -1
  sleep 55; kill $P; ls -la $C/$1.raw | awk '{print $5,$9}'
  adb exec-out screencap -p > $O/$1.png
  adb shell dumpsys media.audio_flinger > $O/$1.flinger.txt
  adb logcat -d | grep -iE "AudioEffect|SystemEffects|Published audio|NativeProcessingAudioSink|SonoraS|AndroidRuntime|MusicPlayer" | tail -60 > $O/$1.logcat.txt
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
  put $pkg $file $W/full.$kind.xml; take mono.$tag $pkg $act mono.wav
done
python3 e2e/analyze.py $C 2>&1 | tee $O/result.txt
for f in $C/*.raw; do ffmpeg -loglevel error -y -f s16le -ar 48000 -ac 2 -i $f -b:a 96k $O/$(basename $f .raw).mp3; done
true
