package com.sonora.player.audio;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.sonora.player.ui.browse.RootViewKt$$ExternalSyntheticLambda4;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AudioSessionManager$configure$1$2 extends AudioDeviceCallback {
    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] addedDevices) {
        OutputKind outputKind;
        Intrinsics.checkNotNullParameter(addedDevices, "addedDevices");
        ArrayList arrayList = new ArrayList();
        for (AudioDeviceInfo audioDeviceInfo : addedDevices) {
            if (audioDeviceInfo.isSink() && AudioSessionManager.knownDeviceIds.add(Integer.valueOf(audioDeviceInfo.getId()))) {
                arrayList.add(audioDeviceInfo);
            }
        }
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = AudioSessionManager.currentRouteName$delegate;
        AudioSessionManager.refreshRoute();
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) it.next();
            OutputRoute outputRoute = OutputRoute.androidAuto;
            int type = audioDeviceInfo2.getType();
            OutputKind outputKind2 = OutputKind.earpiece;
            OutputKind outputKind3 = OutputKind.speaker;
            switch (type) {
                case 1:
                    outputKind = outputKind2;
                    break;
                case 2:
                case 24:
                    outputKind = outputKind3;
                    break;
                case 3:
                case 4:
                case OffsetKt.Right /* 5 */:
                case OffsetKt.End /* 6 */:
                case 19:
                    outputKind = OutputKind.wired;
                    break;
                case 7:
                case 8:
                case 23:
                case 26:
                case 27:
                case 30:
                    outputKind = OutputKind.bluetooth;
                    break;
                case OffsetKt.Start /* 9 */:
                case OffsetKt.Left /* 10 */:
                case 29:
                    outputKind = OutputKind.hdmi;
                    break;
                case 11:
                case 12:
                case 13:
                case 22:
                    outputKind = OutputKind.usb;
                    break;
                case 14:
                case OffsetKt.Horizontal /* 15 */:
                case 16:
                case 17:
                case 18:
                case 20:
                case 25:
                case 28:
                default:
                    outputKind = OutputKind.other;
                    break;
                case 21:
                    outputKind = OutputKind.car;
                    break;
            }
            if (outputKind != outputKind3 && outputKind != outputKind2) {
                RootViewKt$$ExternalSyntheticLambda4 rootViewKt$$ExternalSyntheticLambda4 = AudioSessionManager.onNewDeviceAvailable;
                if (rootViewKt$$ExternalSyntheticLambda4 != null) {
                    rootViewKt$$ExternalSyntheticLambda4.invoke();
                    return;
                }
                return;
            }
        }
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] removedDevices) {
        Intrinsics.checkNotNullParameter(removedDevices, "removedDevices");
        ArrayList arrayList = new ArrayList();
        for (AudioDeviceInfo audioDeviceInfo : removedDevices) {
            if (AudioSessionManager.knownDeviceIds.remove(Integer.valueOf(audioDeviceInfo.getId()))) {
                arrayList.add(audioDeviceInfo);
            }
        }
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = AudioSessionManager.currentRouteName$delegate;
        AudioSessionManager.refreshRoute();
        arrayList.isEmpty();
    }
}
