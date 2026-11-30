package com.sonora.player;

import android.app.Application;

/* loaded from: classes.dex */
public final class SonoraApp extends Application {
    @Override // android.app.Application
    public final void onCreate() {
        super.onCreate();
        App.start(this);
    }
}
