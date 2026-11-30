package com.sonora.player.audio;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableDoubleState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.sonora.player.ui.browse.RootViewKt$$ExternalSyntheticLambda4;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public final class AudioSessionManager {
    public static Context appContext;
    public static AudioManager audioManager;
    public static boolean carConnected;
    public static final AtomicBoolean carQueryRunning;
    public static final ParcelableSnapshotMutableState currentRoute$delegate;
    public static final ParcelableSnapshotMutableState currentRouteName$delegate;
    public static final ParcelableSnapshotMutableDoubleState fileSampleRate$delegate;
    public static final Handler handler;
    public static final ParcelableSnapshotMutableDoubleState hardwareSampleRate$delegate;
    public static final ParcelableSnapshotMutableState isHeadphonesConnected$delegate;
    public static final HashSet knownDeviceIds;
    public static RootViewKt$$ExternalSyntheticLambda4 onNewDeviceAvailable;
    public static final ParcelableSnapshotMutableDoubleState outputLatency$delegate;
    public static CoroutineScope scope;

    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OutputKind.values().length];
            try {
                iArr[2] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[3] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[4] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[5] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[6] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[0] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
        currentRouteName$delegate = AnchoredGroupPath.mutableStateOf("Output", neverEqualPolicy);
        isHeadphonesConnected$delegate = AnchoredGroupPath.mutableStateOf(Boolean.FALSE, neverEqualPolicy);
        hardwareSampleRate$delegate = AnchoredGroupPath.mutableDoubleStateOf(48000.0d);
        outputLatency$delegate = AnchoredGroupPath.mutableDoubleStateOf(0.0d);
        fileSampleRate$delegate = AnchoredGroupPath.mutableDoubleStateOf(0.0d);
        currentRoute$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        knownDeviceIds = new HashSet();
        handler = new Handler(Looper.getMainLooper());
        carQueryRunning = new AtomicBoolean(false);
    }

    public static OutputRoute deviceRoute(AudioManager audioManager2) {
        Object obj;
        String str;
        List audioDevicesForAttributes;
        String obj2;
        String str2 = "";
        if (Build.VERSION.SDK_INT >= 33) {
            audioDevicesForAttributes = audioManager2.getAudioDevicesForAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build());
            Intrinsics.checkNotNullExpressionValue(audioDevicesForAttributes, "getAudioDevicesForAttributes(...)");
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) CollectionsKt.firstOrNull(audioDevicesForAttributes);
            if (audioDeviceInfo != null) {
                OutputRoute outputRoute = OutputRoute.androidAuto;
                int type = audioDeviceInfo.getType();
                CharSequence productName = audioDeviceInfo.getProductName();
                if (productName != null && (obj2 = productName.toString()) != null) {
                    str2 = obj2;
                }
                return PcmDecoder.of(str2, type);
            }
        }
        AudioDeviceInfo[] devices = audioManager2.getDevices(2);
        Intrinsics.checkNotNullExpressionValue(devices, "getDevices(...)");
        ArrayList arrayList = new ArrayList(devices.length);
        for (AudioDeviceInfo audioDeviceInfo2 : devices) {
            OutputRoute outputRoute2 = OutputRoute.androidAuto;
            int type2 = audioDeviceInfo2.getType();
            CharSequence productName2 = audioDeviceInfo2.getProductName();
            if (productName2 == null || (str = productName2.toString()) == null) {
                str = "";
            }
            arrayList.add(PcmDecoder.of(str, type2));
        }
        OutputRoute outputRoute3 = OutputRoute.androidAuto;
        List listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new OutputKind[]{OutputKind.bluetooth, OutputKind.usb, OutputKind.wired, OutputKind.hdmi, OutputKind.car, OutputKind.other, OutputKind.speaker, OutputKind.earpiece});
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int indexOf = listOf.indexOf(((OutputRoute) next).kind);
                do {
                    Object next2 = it.next();
                    int indexOf2 = listOf.indexOf(((OutputRoute) next2).kind);
                    if (indexOf > indexOf2) {
                        next = next2;
                        indexOf = indexOf2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (OutputRoute) obj;
    }

    public static double estimateLatency(AudioManager audioManager2, double d) {
        Double doubleOrNull;
        try {
            Object invoke = AudioManager.class.getMethod("getOutputLatency", Integer.TYPE).invoke(audioManager2, 3);
            Integer num = invoke instanceof Integer ? (Integer) invoke : null;
            int intValue = num != null ? num.intValue() : 0;
            if (intValue > 0) {
                return intValue / 1000.0d;
            }
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
        String property = audioManager2.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER");
        if (property == null || (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(property)) == null) {
            return 0.0d;
        }
        double doubleValue = doubleOrNull.doubleValue();
        if (d > 0.0d) {
            return doubleValue / d;
        }
        return 0.0d;
    }

    public static OutputRoute getCurrentRoute() {
        return (OutputRoute) currentRoute$delegate.getValue();
    }

    public static String getRouteSymbol() {
        OutputRoute currentRoute = getCurrentRoute();
        OutputKind outputKind = currentRoute != null ? currentRoute.kind : null;
        switch (outputKind == null ? -1 : WhenMappings.$EnumSwitchMapping$0[outputKind.ordinal()]) {
            case 1:
                return "headphones";
            case 2:
                return "airpods";
            case 3:
                return "cable.connector";
            case 4:
                return "tv";
            case OffsetKt.Right /* 5 */:
                return "car";
            case OffsetKt.End /* 6 */:
                return "speaker.wave.2.fill";
            default:
                return "speaker.wave.2";
        }
    }

    public static void refreshCarConnection() {
        CoroutineScope coroutineScope;
        Context context = appContext;
        if (context == null || (coroutineScope = scope) == null || !carQueryRunning.compareAndSet(false, true)) {
            return;
        }
        JobKt.launch$default(coroutineScope, null, null, new AudioSessionManager$refreshCarConnection$1(context, null), 3);
    }

    public static void refreshRoute() {
        Object createFailure;
        OutputRoute outputRoute;
        Object createFailure2;
        double doubleValue;
        Object createFailure3;
        AudioManager audioManager2 = audioManager;
        if (audioManager2 == null) {
            return;
        }
        if (carConnected) {
            outputRoute = OutputRoute.androidAuto;
        } else {
            try {
                createFailure = deviceRoute(audioManager2);
            } catch (Throwable th) {
                createFailure = ResultKt.createFailure(th);
            }
            if (createFailure instanceof Result.Failure) {
                createFailure = null;
            }
            outputRoute = (OutputRoute) createFailure;
        }
        try {
            String property = audioManager2.getProperty("android.media.property.OUTPUT_SAMPLE_RATE");
            createFailure2 = property != null ? StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(property) : null;
        } catch (Throwable th2) {
            createFailure2 = ResultKt.createFailure(th2);
        }
        Double d = (Double) (createFailure2 instanceof Result.Failure ? null : createFailure2);
        if (d != null) {
            try {
                doubleValue = d.doubleValue();
            } catch (Throwable th3) {
                createFailure3 = ResultKt.createFailure(th3);
            }
        } else {
            doubleValue = 48000.0d;
        }
        createFailure3 = Double.valueOf(estimateLatency(audioManager2, doubleValue));
        Object valueOf = Double.valueOf(0.0d);
        if (createFailure3 instanceof Result.Failure) {
            createFailure3 = valueOf;
        }
        double doubleValue2 = ((Number) createFailure3).doubleValue();
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = currentRouteName$delegate;
        if (outputRoute != null) {
            if (!Intrinsics.areEqual(getCurrentRoute(), outputRoute)) {
                currentRoute$delegate.setValue(outputRoute);
            }
            parcelableSnapshotMutableState.setValue(outputRoute.label);
            OutputKind outputKind = OutputKind.speaker;
            OutputKind outputKind2 = outputRoute.kind;
            isHeadphonesConnected$delegate.setValue(Boolean.valueOf((outputKind2 == outputKind || outputKind2 == OutputKind.earpiece) ? false : true));
        } else if (getCurrentRoute() == null) {
            parcelableSnapshotMutableState.setValue("Output");
        }
        if (d != null && d.doubleValue() > 0.0d) {
            hardwareSampleRate$delegate.setDoubleValue(d.doubleValue());
        }
        outputLatency$delegate.setDoubleValue(doubleValue2);
    }
}
