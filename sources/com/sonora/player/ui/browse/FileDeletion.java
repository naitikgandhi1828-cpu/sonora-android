package com.sonora.player.ui.browse;

import androidx.compose.runtime.AnchoredGroupPath;
import androidx.compose.runtime.NeverEqualPolicy;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.sonora.player.App;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.JobKt;

/* loaded from: classes.dex */
public abstract class FileDeletion {
    public static final ParcelableSnapshotMutableState result$delegate;
    public static final ParcelableSnapshotMutableState running$delegate;

    public final class Progress {
        public final int done;
        public final String title;
        public final int total;

        public Progress(int i, int i2, String str) {
            this.title = str;
            this.done = i;
            this.total = i2;
        }
    }

    static {
        NeverEqualPolicy neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
        running$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
        result$delegate = AnchoredGroupPath.mutableStateOf(null, neverEqualPolicy);
    }

    public static void start(String str, boolean z, Function2 function2) {
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = running$delegate;
        if (((Progress) parcelableSnapshotMutableState.getValue()) != null) {
            return;
        }
        parcelableSnapshotMutableState.setValue(new Progress(0, 0, str));
        JobKt.launch$default(App.scope, null, null, new FileDeletion$start$1(function2, z, str, null), 3);
    }
}
