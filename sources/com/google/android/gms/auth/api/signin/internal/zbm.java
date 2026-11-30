package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import androidx.compose.ui.draw.DrawResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.internal.GoogleApiManager;
import com.google.android.gms.internal.base.zau;
import com.google.common.base.Splitter;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class zbm {
    public static final Splitter zba = new Splitter("GoogleSignInCommon", new String[0]);

    public static void zbh(Context context) {
        DrawResult.zbc(context).zbd();
        Set set = GoogleApiClient.zaa;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        if (it.hasNext()) {
            ((GoogleApiClient) it.next()).getClass();
            throw new UnsupportedOperationException();
        }
        synchronized (GoogleApiManager.zac) {
            try {
                GoogleApiManager googleApiManager = GoogleApiManager.zad;
                if (googleApiManager != null) {
                    googleApiManager.zam.incrementAndGet();
                    zau zauVar = googleApiManager.zar;
                    zauVar.sendMessageAtFrontOfQueue(zauVar.obtainMessage(10));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
