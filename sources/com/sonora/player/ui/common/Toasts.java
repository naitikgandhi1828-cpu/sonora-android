package com.sonora.player.ui.common;

import android.os.Handler;
import android.os.Looper;
import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import coil.util.Collections;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public final class Toasts {
    public static final ParcelableSnapshotMutableState current$delegate = AnchoredGroupPath.mutableStateOf(null, NeverEqualPolicy.INSTANCE$3);
    public static final SynchronizedLazyImpl mainHandler$delegate = ResultKt.lazy(new Toasts$$ExternalSyntheticLambda0(0));
    public static long nextId;

    public static void onMain(Function0 function0) {
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            function0.invoke();
        } else {
            ((Handler) mainHandler$delegate.getValue()).post(new Toasts$$ExternalSyntheticLambda2(function0, 0));
        }
    }

    public static void show(final long j, final String message, final String str) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (StringsKt.isBlank(message)) {
            return;
        }
        onMain(new Function0() { // from class: com.sonora.player.ui.common.Toasts$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = Toasts.current$delegate;
                long j2 = Toasts.nextId + 1;
                Toasts.nextId = j2;
                Toasts.current$delegate.setValue(new ToastMessage(j2, message, str, Collections.coerceIn(j, 800L, 10000L)));
                return Unit.INSTANCE;
            }
        });
    }
}
