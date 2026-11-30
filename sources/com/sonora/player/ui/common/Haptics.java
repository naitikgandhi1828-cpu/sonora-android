package com.sonora.player.ui.common;

import android.os.Build;
import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;

/* loaded from: classes.dex */
public abstract class Haptics {
    public static WeakReference view = new WeakReference(null);

    public static void perform(int i) {
        try {
            View view2 = (View) view.get();
            if (view2 != null) {
                view2.performHapticFeedback(i);
            }
        } catch (Throwable th) {
            ResultKt.createFailure(th);
        }
    }

    public static void success() {
        perform(Build.VERSION.SDK_INT >= 30 ? 16 : 1);
    }
}
